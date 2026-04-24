package base_de_datos.example.ProyectoBd.service;

import base_de_datos.example.ProyectoBd.model.AuditoriaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import base_de_datos.example.ProyectoBd.model.PromedioDTO;

@Service
public class AuditoriaService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<AuditoriaDTO> getAllAuditorias(String keyword) {
        String sql;
        Object[] params;

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql = "SELECT * FROM V_AUDITORIAS WHERE UPPER(TERC_NOMBRES) LIKE UPPER(?) OR UPPER(TERC_APELLIDOS) LIKE UPPER(?) ORDER BY FECHA DESC";
            String likeKeyword = "%" + keyword.trim() + "%";
            params = new Object[]{likeKeyword, likeKeyword};
        } else {
            sql = "SELECT * FROM V_AUDITORIAS ORDER BY FECHA DESC";
            params = new Object[]{};
        }

        return jdbcTemplate.query(sql, params, new RowMapper<AuditoriaDTO>() {
            @Override
            public AuditoriaDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
                AuditoriaDTO dto = new AuditoriaDTO();
                dto.setFecha(rs.getTimestamp("FECHA"));
                dto.setUsuario(rs.getString("USUARIO"));
                dto.setTerceroId(rs.getLong("TERC_ID"));
                dto.setNombres(rs.getString("TERC_NOMBRES"));
                dto.setApellidos(rs.getString("TERC_APELLIDOS"));
                dto.setCursoId(rs.getLong("CURS_ID"));
                dto.setAsignatura(rs.getString("ASIG_ASIGNATURA"));
                dto.setNotaAnt(rs.getDouble("HIST_NOTA_ANT"));
                dto.setNotaDesp(rs.getDouble("HIST_NOTA_DESP"));
                return dto;
            }
        });
    }

    public List<PromedioDTO> getPromediosGenerales(String keyword) {
        String sql;
        Object[] params;

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql = "SELECT TERC_ID, TERC_NOMBRES, TERC_APELLIDOS, SP_PROMEDIO(TERC_ID) AS PROMEDIO " +
                  "FROM TERCEROS " +
                  "WHERE (UPPER(TERC_NOMBRES) LIKE UPPER(?) OR UPPER(TERC_APELLIDOS) LIKE UPPER(?)) " +
                  "AND SP_PROMEDIO(TERC_ID) IS NOT NULL " +
                  "ORDER BY TERC_APELLIDOS, TERC_NOMBRES";
            String likeKeyword = "%" + keyword.trim() + "%";
            params = new Object[]{likeKeyword, likeKeyword};
        } else {
            sql = "SELECT TERC_ID, TERC_NOMBRES, TERC_APELLIDOS, SP_PROMEDIO(TERC_ID) AS PROMEDIO " +
                  "FROM TERCEROS " +
                  "WHERE SP_PROMEDIO(TERC_ID) IS NOT NULL " +
                  "ORDER BY TERC_APELLIDOS, TERC_NOMBRES";
            params = new Object[]{};
        }

        return jdbcTemplate.query(sql, params, new RowMapper<PromedioDTO>() {
            @Override
            public PromedioDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
                PromedioDTO dto = new PromedioDTO();
                dto.setTerceroId(rs.getLong("TERC_ID"));
                dto.setNombres(rs.getString("TERC_NOMBRES"));
                dto.setApellidos(rs.getString("TERC_APELLIDOS"));
                dto.setPromedio(rs.getDouble("PROMEDIO"));
                return dto;
            }
        });
    }
}
