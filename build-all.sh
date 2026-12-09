#!/bin/sh

set -eu

PROJECT_ROOT=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)

for minecraft_version in 26.1 26.2 26.3 26.4; do
    project_dir="$PROJECT_ROOT/versions/$minecraft_version"
    echo "Building BetterSugarcane for Minecraft $minecraft_version"
    "$project_dir/gradlew" -p "$project_dir" build "$@"
done
