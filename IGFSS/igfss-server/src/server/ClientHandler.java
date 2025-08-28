package server;

import java.io.*;
import java.net.Socket;
import model.Member;
import model.OlderCouple;
import model.YoungFamily;
import net.Request;
import net.Response;
import storage.FileManager;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final FileManager fileManager;

    public ClientHandler(Socket socket, FileManager fileManager) {
        this.socket = socket;
        this.fileManager = fileManager;
    }

    @Override
    public void run() {
        try (ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream())) {

            while (true) {
                Object obj = in.readObject();
                if (!(obj instanceof Request)) {
                    out.writeObject(new Response(false, "Invalid request object."));
                    out.flush();
                    continue;
                }
                Request req = (Request) obj;
                switch (req.getType()) {
                    case REGISTER_OLDER -> handleRegisterOlder(req, out);
                    case REGISTER_YOUNG -> handleRegisterYoung(req, out);
                    case LIST_FIDN -> handleListFidn(out);
                    case GET_DETAILS -> handleGetDetails(req, out);
                    default -> {
                        out.writeObject(new Response(false, "Unknown request"));
                        out.flush();
                    }
                }
            }
        } catch (EOFException eof) {
            // client closed
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { socket.close(); } catch (IOException ignored) {}
        }
    }

    private void handleRegisterOlder(Request req, ObjectOutputStream out) throws IOException {
        try {
            OlderCouple oc = (OlderCouple) req.getPayload();
            if (oc.getFidn() <= 0) {
                oc.setFidn(fileManager.computeNextFidn());
            }
            fileManager.saveOlder(oc);
            out.writeObject(new Response(true, "Older Couple registered with FIDN " + oc.getFidn(), oc.getFidn()));
            out.flush();
        } catch (Exception ex) {
            out.writeObject(new Response(false, "Registration failed: " + ex.getMessage()));
            out.flush();
        }
    }

    private void handleRegisterYoung(Request req, ObjectOutputStream out) throws IOException {
        try {
            YoungFamily yf = (YoungFamily) req.getPayload();
            if (yf.getFidn() <= 0) {
                yf.setFidn(fileManager.computeNextFidn());
            }
            fileManager.saveYoung(yf);
            out.writeObject(new Response(true, "Young Family registered with FIDN " + yf.getFidn(), yf.getFidn()));
            out.flush();
        } catch (Exception ex) {
            out.writeObject(new Response(false, "Registration failed: " + ex.getMessage()));
            out.flush();
        }
    }

    private void handleListFidn(ObjectOutputStream out) throws IOException {
        try {
            var list = fileManager.listAllFidn();
            out.writeObject(new Response(true, "List of FIDNs", list));
            out.flush();
        } catch (Exception ex) {
            out.writeObject(new Response(false, "Could not list FIDNs: " + ex.getMessage()));
            out.flush();
        }
    }

    private void handleGetDetails(Request req, ObjectOutputStream out) throws IOException {
        try {
            int fidn = (int) req.getPayload();
            Member m = fileManager.findByFidn(fidn);
            if (m == null) {
                out.writeObject(new Response(false, "FIDN not found"));
            } else {
                // For privacy per spec: return names + phone + email of spouses
                var details = new String[]{
                        m.getSpouse1().toString(),
                        m.getSpouse2().toString(),
                        "Type=" + m.getType(),
                        "Address=" + m.getResidentialAddress()
                };
                out.writeObject(new Response(true, "Details for FIDN " + fidn, details));
            }
            out.flush();
        } catch (Exception ex) {
            out.writeObject(new Response(false, "Error: " + ex.getMessage()));
            out.flush();
        }
    }
}
