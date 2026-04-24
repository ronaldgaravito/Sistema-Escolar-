package base_de_datos.example.ProyectoBd.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

import base_de_datos.example.ProyectoBd.model.Programa;
import base_de_datos.example.ProyectoBd.repository.ProgramaRepository;


@Service
public class ProgramaImportService {

    private final ProgramaRepository repository;
    private final DataFormatter dataFormatter = new DataFormatter();

    public ProgramaImportService(ProgramaRepository repository) {
        this.repository = repository;
    }

    public int importFromFile(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IOException("Debes seleccionar un archivo para importar");
        }

        String filename = file.getOriginalFilename();
        if (filename == null) {
            throw new IOException("No fue posible identificar el nombre del archivo");
        }

        String lowerFilename = filename.toLowerCase();
        if (lowerFilename.endsWith(".csv")) {
            return importFromCsv(file);
        }
        if (lowerFilename.endsWith(".xlsx") || lowerFilename.endsWith(".xls")) {
            return importFromExcel(file);
        }

        throw new IOException("Formato no soportado. Usa .csv, .xls o .xlsx");
    }

    private int importFromCsv(MultipartFile file) throws IOException {
        try (InputStream is = file.getInputStream(); InputStreamReader reader = new InputStreamReader(is); CSVReader csvReader = new CSVReader(reader)) {

            String[] row;
            // Encabezado
            csvReader.readNext();
            List<Programa> toSave = new ArrayList<>();

            while ((row = csvReader.readNext()) != null) {
                Long id = parseRequiredId(row.length > 0 ? row[0] : null);
                String programaName = row.length > 1 ? row[1] : null;
                if (id == null || programaName == null || programaName.isBlank()) {
                    continue;
                }

                Programa p = new Programa();
                p.setId(id);
                p.setPrograma(programaName.trim());
                toSave.add(p);
            }
            return saveProgramas(toSave);
        } catch (CsvValidationException e) {
            throw new IOException("Error al leer el archivo CSV", e);
        }
    }

    private int importFromExcel(MultipartFile file) throws IOException {
        try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            if (sheet == null) {
                return 0;
            }

            List<Programa> toSave = new ArrayList<>();
            boolean firstRow = true;

            for (Row row : sheet) {
                if (firstRow) {
                    firstRow = false;
                    continue;
                }

                String rawId = getCellText(row.getCell(0));
                String programaName = getCellText(row.getCell(1));
                Long id = parseRequiredId(rawId);

                if (id == null || programaName == null || programaName.isBlank()) {
                    continue;
                }

                Programa p = new Programa();
                p.setId(id);
                p.setPrograma(programaName.trim());
                toSave.add(p);
            }

            return saveProgramas(toSave);
        } catch (Exception e) {
            throw new IOException("Error al leer el archivo Excel", e);
        }
    }

    private int saveProgramas(List<Programa> programas) {
        if (programas.isEmpty()) {
            return 0;
        }
        repository.saveAll(programas);
        return programas.size();
    }

    private String getCellText(Cell cell) {
        if (cell == null) {
            return null;
        }
        String value = dataFormatter.formatCellValue(cell);
        return value == null ? null : value.trim();
    }

    private Long parseRequiredId(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            return null;
        }

        String normalized = rawValue.trim();
        if (normalized.endsWith(".0")) {
            normalized = normalized.substring(0, normalized.length() - 2);
        }

        try {
            return Long.valueOf(normalized);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
