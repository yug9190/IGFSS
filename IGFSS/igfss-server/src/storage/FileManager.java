package storage;

import model.Member;
import model.OlderCouple;
import model.YoungFamily;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private final File olderFile = new File("older_couples.dat");
    private final File youngFile = new File("young_families.dat");

    public synchronized void saveOlder(OlderCouple oc) throws IOException {
        boolean append = olderFile.exists() && olderFile.length() > 0;
        try (FileOutputStream fos = new FileOutputStream(olderFile, true);
             ObjectOutputStream oos = append
                     ? new AppendableObjectOutputStream(fos, true)
                     : new ObjectOutputStream(fos)) {
            oos.writeObject(oc);
        }
    }

    public synchronized void saveYoung(YoungFamily yf) throws IOException {
        boolean append = youngFile.exists() && youngFile.length() > 0;
        try (FileOutputStream fos = new FileOutputStream(youngFile, true);
             ObjectOutputStream oos = append
                     ? new AppendableObjectOutputStream(fos, true)
                     : new ObjectOutputStream(fos)) {
            oos.writeObject(yf);
        }
    }

    public synchronized List<OlderCouple> readAllOlder() throws IOException, ClassNotFoundException {
        List<OlderCouple> list = new ArrayList<>();
        if (!olderFile.exists() || olderFile.length() == 0) return list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(olderFile))) {
            while (true) {
                Object obj = ois.readObject();
                if (obj instanceof OlderCouple) list.add((OlderCouple) obj);
            }
        } catch (EOFException eof) {
            // done
        }
        return list;
    }

    public synchronized List<YoungFamily> readAllYoung() throws IOException, ClassNotFoundException {
        List<YoungFamily> list = new ArrayList<>();
        if (!youngFile.exists() || youngFile.length() == 0) return list;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(youngFile))) {
            while (true) {
                Object obj = ois.readObject();
                if (obj instanceof YoungFamily) list.add((YoungFamily) obj);
            }
        } catch (EOFException eof) {
            // done
        }
        return list;
    }

    public synchronized List<Integer> listAllFidn() throws IOException, ClassNotFoundException {
        List<Integer> ids = new ArrayList<>();
        for (OlderCouple oc : readAllOlder()) ids.add(oc.getFidn());
        for (YoungFamily yf : readAllYoung()) ids.add(yf.getFidn());
        ids.sort(Integer::compareTo);
        return ids;
    }

    public synchronized Member findByFidn(int fidn) throws IOException, ClassNotFoundException {
        for (OlderCouple oc : readAllOlder()) if (oc.getFidn() == fidn) return oc;
        for (YoungFamily yf : readAllYoung()) if (yf.getFidn() == fidn) return yf;
        return null;
    }

    public synchronized int computeNextFidn() throws IOException, ClassNotFoundException {
        int max = 0;
        for (OlderCouple oc : readAllOlder()) max = Math.max(max, oc.getFidn());
        for (YoungFamily yf : readAllYoung()) max = Math.max(max, yf.getFidn());
        return max + 1;
    }
}
