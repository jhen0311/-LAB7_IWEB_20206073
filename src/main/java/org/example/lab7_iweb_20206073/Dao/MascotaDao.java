package org.example.lab7_iweb_20206073.Dao;

import org.example.lab7_iweb_20206073.Bean.Dueno;
import org.example.lab7_iweb_20206073.Bean.Especie;
import org.example.lab7_iweb_20206073.Bean.Mascota;
import org.example.lab7_iweb_20206073.Bean.Veterinario;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MascotaDao extends DaoBase {

    //metodo para listar mascotas
    public List<Mascota> listar() {

        List<Mascota> lista = new ArrayList<>();

        String sql =
                "SELECT m.*, " +
                        "e.nombre especie, " +
                        "v.nombre veterinario, " +
                        "d.nombre dueno " +
                        "FROM mascota m " +
                        "INNER JOIN especie e " +
                        "ON m.especie_id=e.idespecie " +
                        "INNER JOIN veterinario v " +
                        "ON m.veterinario_id=v.idveterinario " +
                        "INNER JOIN dueno d " +
                        "ON m.dueno_id=d.iddueno";


        try {

            PreparedStatement ps =
                    getConnection().prepareStatement(sql);


            ResultSet rs = ps.executeQuery();


            while (rs.next()) {

                Mascota m = new Mascota();

                m.setIdmascota(rs.getInt("idmascota"));
                m.setNombre(rs.getString("nombre"));
                m.setEdad(rs.getInt("edad"));
                m.setPeso(rs.getDouble("peso"));

                Especie e = new Especie();
                e.setNombre(rs.getString("especie"));

                Veterinario v = new Veterinario();
                v.setNombre(rs.getString("veterinario"));

                Dueno d = new Dueno();
                d.setNombre(rs.getString("dueno"));

                m.setEspecie(e);
                m.setVeterinario(v);
                m.setDueno(d);


                lista.add(m);

            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return lista;
    }


    @Override
    public void crear(Object obj) {

        Mascota m = (Mascota) obj;

        String sql =
                "INSERT INTO mascota(nombre,edad,peso,especie_id,veterinario_id,dueno_id)"
                        +
                        " VALUES(?,?,?,?,?,?)";


        try {

            PreparedStatement ps =
                    getConnection().prepareStatement(sql);


            ps.setString(1, m.getNombre());
            ps.setInt(2, m.getEdad());
            ps.setDouble(3, m.getPeso());

            ps.setInt(4, m.getEspecie().getIdespecie());
            ps.setInt(5, m.getVeterinario().getIdveterinario());
            ps.setInt(6, m.getDueno().getIddueno());


            ps.executeUpdate();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
        //BORRAR

    @Override
    public void borrar(int id){

        try{

            try (PreparedStatement ps = getConnection()
                    .prepareStatement(
                            "DELETE FROM mascota WHERE idmascota=?"
                    )) {


                ps.setInt(1, id);
                ps.executeUpdate();
            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    // FILTR0:
    public List<Mascota> filtrarEspecie(int id){
        String sql = "SELECT * FROM mascota WHERE especie_id=?";

    }

}
