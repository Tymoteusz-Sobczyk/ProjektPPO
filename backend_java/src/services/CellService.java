package services;

import repositories.*;

public class CellService implements ICellService{
    private final ICellRepository cellRepository;
    private  final IInspectionRepository inspectionRepository;

    public CellService(ICellRepository cellRepository, IInspectionRepository inspectionRepository) {
        this.cellRepository = cellRepository;
        this.inspectionRepository = inspectionRepository;
    }
}
