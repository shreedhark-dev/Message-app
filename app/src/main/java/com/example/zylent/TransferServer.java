package com.example.zylent;

import android.util.Log;import java.io.IOException;
import java.util.Map;

import fi.iki.elonen.NanoHTTPD;

/**
 * A simple, local HTTP server that runs on the "new phone" to accept
 * a connection from the "old phone" and receive the account data.
 */
public class TransferServer extends NanoHTTPD {

    private static final String TAG = "TransferServer";

    public TransferServer(int port) throws IOException {
        super(port);
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        Log.d(TAG, "Server started on port: " + port);
    }

    @Override
    public Response serve(IHTTPSession session) {
        // This method is called when the "old phone" connects.
        Log.d(TAG, "Received connection from: " + session.getRemoteIpAddress());

        // TODO: In a real implementation, we would handle file uploads here.
        // For now, we just acknowledge the connection.

        String responseMessage = "Connection successful. Ready for data.";
        return newFixedLengthResponse(Response.Status.OK, "text/plain", responseMessage);
    }
}
