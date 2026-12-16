#!/usr/bin/env bash
#set -euo pipefail
#
## Start one Appium server per configured server URL/port in devices.properties.
## Keep this script running in its own terminal. Change ports to match your config.
#appium --address 127.0.0.1 --port 4723 &
#P1=$!
#appium --address 127.0.0.1 --port 4724 &
#P2=$!
##appium --address 127.0.0.1 --port 4727 &
##P3=$!
##appium --address 127.0.0.1 --port 4729 &
##P4=$!
#
#cleanup() {
#  kill "$P1" "$P2" "$P3" "$P4" 2>/dev/null || true
#}
#trap cleanup EXIT INT TERM
#wait


#!/usr/bin/env bash

set -euo pipefail

# Start Appium Servers
appium --address 127.0.0.1 --port 4723 > appium4723.log 2>&1 &
P1=$!

appium --address 127.0.0.1 --port 4724 > appium4724.log 2>&1 &
P2=$!

echo "Appium Server 4723 PID: $P1"
echo "Appium Server 4724 PID: $P2"

cleanup() {
    echo "Stopping Appium servers..."
    kill "$P1" "$P2" 2>/dev/null || true
}

trap cleanup EXIT INT TERM

wait