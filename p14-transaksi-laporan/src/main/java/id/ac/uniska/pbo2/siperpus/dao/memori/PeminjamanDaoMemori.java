package id.ac.uniska.pbo2.siperpus.dao.memori;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao; import id.ac.uniska.pbo2.siperpus.model.Peminjaman; import java.util.*;
public class PeminjamanDaoMemori implements PeminjamanDao {private final List<Peminjaman> daftar=new ArrayList<>();private int idTerakhir;
 public Peminjaman tambah(Peminjaman p){Peminjaman b=p.denganId(++idTerakhir);daftar.add(b);return b;} public Peminjaman cariId(int id){return daftar.stream().filter(p->p.id()==id).findFirst().orElse(null);} public void ubah(Peminjaman p){for(int i=0;i<daftar.size();i++)if(daftar.get(i).id()==p.id()){daftar.set(i,p);return;}} public int jumlahAktif(int id){return (int)daftar.stream().filter(p->p.anggotaId()==id&&!p.sudahKembali()).count();}
}
