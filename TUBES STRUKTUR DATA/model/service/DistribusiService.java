package model.service;

import model.datastructure.IBSTPrioritas;
import model.datastructure.IGudangStok;
import model.datastructure.IListPosko;

public class DistribusiService implements IPoskoService, IGudangService {
    private IListPosko listPosko;
    private IGudangStok gudangStok;
    private IBSTPrioritas bstPrioritas;

    public DistribusiService(IListPosko listPosko, IGudangStok gudangStok, IBSTPrioritas bstPrioritas) {
        this.listPosko = listPosko;
        this.gudangStok = gudangStok;
        this.bstPrioritas = bstPrioritas;
    }
    
}
