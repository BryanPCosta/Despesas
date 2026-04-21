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

    public List<Despesa> buscarPorDescricao (String desc){
        List<Despesa> resultado = new ArrayList<>();

        for (Despesa a:despesas) {
            if (a.getDescricao().equals(desc)) {
                resultado.add(a);
            }
        }
        return resultado;

    }

    public Despesa removerPorIndice(int indice) {
        if (indice >= 0 && indice < despesas.size()) {
            return despesas.remove(indice);
        }
        return null;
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
