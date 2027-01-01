package org.scip_code.scip_java.aggregator;

import java.io.IOException;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/** Low-level methods to write raw SCIP bytes into the output stream. */
public class ScipOutputStream {
  private final OutputStream out;
  private final ConcurrentLinkedDeque<byte[]> buffer;
  private final AtomicBoolean isFlushing;

  public ScipOutputStream(OutputStream out) {
    this.out = out;
    this.buffer = new ConcurrentLinkedDeque<>();
    this.isFlushing = new AtomicBoolean(false);
  }

  public void write(byte[] bytes) {
    if (bytes.length == 0) return;
    buffer.add(bytes);
  }

  /** Flushes buffered bytes and closes the underlying stream. */
  public void close() throws IOException {
    try {
      flush();
    } finally {
      out.close();
    }
  }

  public void flush() throws IOException {
    if (isFlushing.compareAndSet(false, true)) {
      byte[] bytes = buffer.poll();
      while (bytes != null) {
        out.write(bytes);
        bytes = buffer.poll();
      }
      out.flush();
      isFlushing.set(false);
    }
  }
}
