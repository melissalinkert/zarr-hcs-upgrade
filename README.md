zarr-hcs-upgrade
================

Experimental OME-Zarr HCS layout translation. Entirely unsupported, do not use this for anything.

Intended to test updating a 0.5/0.6 HCS layout to the draft layout described in https://github.com/ome/ngff-rfc8-revisions/pull/77.
Lessons learned here can eventually be used in tools like [bioformats2raw](https://github.com/glencoesoftware/bioformats2raw).

*This repository may be deleted at any time. It will not become a supported tool for updating data.*

Usage
-----

See above. Please don't do something like this:


```
./gradlew clean build
cd build/distributions
unzip *.zip
cd zarr-hcs-upgrade*
bin/zarr-hcs-upgrade <path to 0.5/0.6 zarr> <path to output zarr>
```
