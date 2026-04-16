package Services;

import Entities.Despesa;

import java.util.ArrayList;
import java.util.List;

public class DespesaService {
    private List<Despesa> despesas = new ArrayList<>();


    public void adicionar(Despesa despesa){
        this.despesas.add(despesa);
    }

    public List<Despesa> listarTodos(){
        return this.despesas;
    }

    public Despesa buscarPorDescricao (String desc){
        for (Despesa a:despesas) {
            if (a.getDescricao().equals(desc)) {
                return a;
            }
        }
        return null;

    }

    public Boolean remover(String desc){
        return despesas.removeIf(a -> a.getDescricao().equals(desc));
    }

    public Double totalValor (){
        Double valor = 0.0;
        for (Despesa a: despesas)
         if(a != null){
             valor += a.getValor();
         }
        return valor;
    }
    public Double totalPorCategoria (String name){
        Double valor = 0.0;
        for(Despesa a : despesas){
           if(a.getCategoria().getName().equals(name)){
               valor += a.getValor();
           }
        }
        return valor;
    }




}
