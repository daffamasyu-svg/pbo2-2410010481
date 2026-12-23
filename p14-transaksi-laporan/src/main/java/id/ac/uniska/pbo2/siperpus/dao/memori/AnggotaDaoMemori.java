package id.ac.uniska.pbo2.siperpus.dao.memori;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao; import id.ac.uniska.pbo2.siperpus.model.Anggota; import java.util.*;
public class AnggotaDaoMemori implements AnggotaDao { private final List<Anggota> daftar=new ArrayList<>(); private int idTerakhir;
 public List<Anggota> semua(){return daftar.stream().sorted(Comparator.comparing(Anggota::npm)).toList();}
 public List<Anggota> cari(String k){String x=k.toLowerCase();return daftar.stream().filter(a->a.npm().contains(x)||a.nama().toLowerCase().contains(x)).toList();}
 public Anggota cariId(int id){return daftar.stream().filter(a->a.id()==id).findFirst().orElse(null);} public Anggota cariNpm(String n){return daftar.stream().filter(a->a.npm().equals(n)).findFirst().orElse(null);}
 public Anggota tambah(Anggota a){Anggota b=a.denganId(++idTerakhir);daftar.add(b);return b;} public void ubah(Anggota a){for(int i=0;i<daftar.size();i++)if(daftar.get(i).id()==a.id()){daftar.set(i,a);return;}} public void hapus(int id){daftar.removeIf(a->a.id()==id);}
}
