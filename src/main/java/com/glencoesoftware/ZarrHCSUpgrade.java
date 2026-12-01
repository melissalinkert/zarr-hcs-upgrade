/**
 * Copyright (c) 2026 Glencoe Software, Inc. All rights reserved.
 *
 * This software is distributed under the terms described by the LICENSE.txt
 * file you can find at the root of the distribution bundle.  If the file is
 * missing please request a copy by contacting info@glencoesoftware.com
 */
package com.glencoesoftware;

import dev.zarr.zarrjava.store.FilesystemStore;
import dev.zarr.zarrjava.v3.Array;
import dev.zarr.zarrjava.v3.DataType;
import dev.zarr.zarrjava.v3.Group;

public class ZarrHCSUpgrade {

  private FilesystemStore inputStore;
  private FilesystemStore outputStore;

  public ZarrHCSUpgrade(String input, String output) {
    inputStore = new FilesystemStore(input);
    outputStore = new FilesystemStore(output);
  }

  public void resave() {

  }

  public static void main(String[] args) throws Exception {
    ZarrHCSUpgrade upgrader = new ZarrHCSUpgrade(args[0], args[1]);
    upgrader.resave();
  }
}
