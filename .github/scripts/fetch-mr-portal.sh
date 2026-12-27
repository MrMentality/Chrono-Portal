#!/usr/bin/env bash
# The official Modrinth 2.3.0 primary file is byte-identical to the GitHub release asset.
set -euo pipefail
if [[ $# != 1 || "${1##*/}" != 'mr-portal-2.3.0.jar' || -e "$1" || -L "$1" ]]; then
    echo 'Usage: fetch-mr-portal.sh /new/path/mr-portal-2.3.0.jar (existing parent directory required)' >&2
    exit 2
fi
target=$1
tmp=$(mktemp "$(dirname "$target")/.mr-portal-2.3.0.XXXXXX")
trap 'rm -f -- "$tmp"' EXIT
curl --fail --silent --show-error --location --retry 2 --max-time 120 \
    --proto '=https' --proto-redir '=https' \
    'https://cdn.modrinth.com/data/mdzZXhdv/versions/bpZ5E5zH/mr-portal-2.3.0.jar' \
    --output "$tmp"
printf '%s  %s\n' '7c2a4b8734d40c3483cd0d442ad825b4bf05c70f6f3e0adc761cd6e6b2ca7856' "$tmp" | sha256sum --check
# Exclusive creation: never overwrite a local JAR even if another process created it.
ln -T -- "$tmp" "$target"
