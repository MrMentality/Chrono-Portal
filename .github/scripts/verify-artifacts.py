"""Check the real remapped and sources JARs without opening Minecraft."""
import json
from pathlib import Path
import struct
import zipfile


def require(condition, message):
    if not condition:
        raise SystemExit(message)


root = Path(__file__).resolve().parents[2]
properties = dict(line.split("=", 1) for line in (root / "gradle.properties").read_text().splitlines()
                  if "=" in line and not line.startswith("#"))
version = properties["mod_version"]
jar_name = f'{properties["archives_base_name"]}-{version}'
out = root / "build" / "libs"
runtime = out / f"{jar_name}.jar"
sources = out / f"{jar_name}-sources.jar"
license_bytes = (root / "LICENSE").read_bytes()
expected = {runtime, sources}
require(set(out.glob("*.jar")) == expected, f"Expected exactly these build JARs: {expected}")
with zipfile.ZipFile(runtime) as jar:
    require(jar.testzip() is None, "Runtime JAR CRC check failed")
    names = set(jar.namelist())
    require(len(names) == len(jar.infolist()), "Runtime JAR has duplicate ZIP entries")
    meta = json.loads(jar.read("fabric.mod.json"))
    require(meta["id"] == "chrono_portal" and meta["version"] == version, "Invalid mod ID/version")
    require(meta["license"] == "GPL-3.0-only", "Incorrect SPDX license in mod metadata")
    require(meta["contact"]["sources"] == "https://github.com/MrMentality/Chrono-Portal",
            "Incorrect repository URL")
    require("mr-portal" in meta["depends"], "Missing base mod dependency")
    require("LICENSE" in jar.namelist() and jar.read("LICENSE") == license_bytes, "Runtime JAR missing exact GPL license text")
    for group in ("main", "client"):
        for entrypoint in meta["entrypoints"][group]:
            require(entrypoint.replace(".", "/") + ".class" in names, f"Missing entrypoint: {entrypoint}")
    for mixin_config in meta["mixins"]:
        mixin = json.loads(jar.read(mixin_config))
        for kind in ("mixins", "client", "server"):
            for name in mixin.get(kind, []):
                path = (mixin["package"] + "." + name).replace(".", "/") + ".class"
                require(path in names, f"Missing mixin class: {path}")
    classes = [n for n in names if n.endswith(".class")]
    require(classes and all(n.startswith("com/mentality/mrportalchrono/") for n in classes),
            "No Chrono classes or unexpected bundled dependency classes")
    for name in classes:
        data = jar.read(name)
        require(data[:4] == b"\xca\xfe\xba\xbe" and struct.unpack(">H", data[6:8])[0] == 61,
                f"Expected Java 17 bytecode: {name}")
with zipfile.ZipFile(sources) as jar:
    require(jar.testzip() is None, "Sources JAR CRC check failed")
    require("LICENSE" in jar.namelist() and jar.read("LICENSE") == license_bytes, "Sources JAR missing exact GPL license text")
    require("com/mentality/mrportalchrono/ChronoPortal.java" in jar.namelist(), "Missing main source")
    require("com/mentality/mrportalchrono/ChronoPortalClient.java" in jar.namelist(), "Missing client source")
print(f"Verified {runtime.name} and {sources.name}: {len(classes)} Java 17 classes, metadata, exact license and sources.")
