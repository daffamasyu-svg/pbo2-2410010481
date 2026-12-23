package id.ac.uniska.pbo2.siperpus.model;
import java.time.LocalDate;
public record Peminjaman(int id,int anggotaId,int bukuId,LocalDate tanggalPinjam,LocalDate jatuhTempo,LocalDate tanggalKembali,long denda){
 public boolean sudahKembali(){return tanggalKembali!=null;}
 public Peminjaman denganId(int idBaru){return new Peminjaman(idBaru,anggotaId,bukuId,tanggalPinjam,jatuhTempo,tanggalKembali,denda);}
 public Peminjaman selesai(LocalDate tanggal,long dendaAkhir){return new Peminjaman(id,anggotaId,bukuId,tanggalPinjam,jatuhTempo,tanggal,dendaAkhir);}
 public Peminjaman denganJatuhTempo(LocalDate tanggal){return new Peminjaman(id,anggotaId,bukuId,tanggalPinjam,tanggal,tanggalKembali,denda);}
}
