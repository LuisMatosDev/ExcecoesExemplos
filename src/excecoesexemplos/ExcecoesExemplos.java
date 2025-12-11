/*
 * Exemplos de aplicacao de excecoes 
 */
package excecoesexemplos;

class IndexIsPair extends Exception {

    IndexIsPair() {
        super();
    }

    IndexIsPair( String s ) {
           super( s );
    }
}

public class ExcecoesExemplos {

    // metodo usado em SITUACAO 3, 4, 5 e 6
    static void metodo( int []v, int i  ) throws IndexOutOfBoundsException,
                                                 ArithmeticException {
        try{
            if( i % 2 == 0 && i != 0 ){
                throw new IndexOutOfBoundsException( "Indice par" );
            }
            if( i == 0 ){
                throw new ArithmeticException( "Indice 0" );
            }
            
            System.out.println( "(Metodo) v[" + i + "] = " + v[i] );    
            System.out.println( "(Metodo) não gerou excepção");
        }
        // Exceção tratada dentro do método, sem propagação ao método main
        catch( IndexOutOfBoundsException e ){
            System.out.println( "Excepção tratada em metodo(): " + e.getMessage() );
        }
      }
    
    public static void main(String[] args) {
        
        // =================== ALTERAÇÃO CRÍTICA =========================
        // ORIGINAL: int []vector = {......}; (comentado, não compilava)
        // CORREÇÃO: Inicialização do vetor para permitir execução
        // ===============================================================
        int []vector = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        
        
        // ======================== SITUACAO 1 =================================
        // RESULTADO ESPERADO: Demonstra exceções personalizadas e bloco finally  
        // - Índices pares: lançam IndexIsPair (exceção personalizada)
        // - Índices ímpares fora do vetor: ArrayOutOfBoundsException
        // - Índices ímpares válidos: execução normal
        // - Finally executa SEMPRE para cada iteração
        // =====================================================================
        System.out.println( "\n**** SITUACAO 1");
        
        for( int i=-5; i<10; i++ ){
            try{
                if( i % 2 == 0 ){
                    throw new IndexIsPair( "" + i );
                }
                // ==================== ALTERAÇÃO NECESSÁRIA ====================
                // ORIGINAL: Acesso direto ao vetor sem verificação
                // PROBLEMA: Para índices negativos ou >=10, causaria exceção
                // CORREÇÃO: Verificação explícita antes do acesso
                if(i >= 0 && i < vector.length){
                    System.out.println( "(Ciclo 1) vector[" + i + "] = " + vector[i] );
                }
                else{
                    throw new ArrayIndexOutOfBoundsException("Índice " + i + " fora dos limites");
                }
                // ==============================================================
                System.out.println( "(Ciclo 1) Nao gerou excecao!");
            }
            catch( ArrayIndexOutOfBoundsException e ){
                System.out.println( "(Ciclo 1) ArrayIndexOutOfBounds: " + e.getMessage() );
            }
            catch( IndexIsPair e ){
                System.out.println( "(Ciclo 1) IndexIsPair: " + e.getMessage() );
            }
            finally{
                // RESULTADO: Executa sempre, mesmo com exceção
                System.out.println( "(Ciclo 1) Finally: i = " + i );
            }
        }
        
        // ======================== SITUAÇÃO 2 =================================
        // RESULTADO ESPERADO: Demonstra múltiplos tipos de exceção
        // - i=0: ArithmeticException (divisão por zero)
        // - i=3: ArrayIndexOutOfBoundsException (lançada manualmente)
        // - i=1,2,4: Execução normal
        // =====================================================================
        System.out.println( "\n**** SITUACAO 2");
        
        for( int i=0; i<5; i++ ){
            try{
                if( i == 3 ){
                  throw new ArrayIndexOutOfBoundsException( "Nao gosto do 3");
                }
                // =================== ALTERAÇÃO NECESSÁRIA ====================
                // ORIGINAL: Divisão direta sem verificar i=0
                // PROBLEMA: i=0 causaria ArithmeticException não controlada
                // CORREÇÃO: Verificação explícita para divisão por zero
                if(i != 0){
                    System.out.println( "(Ciclo 2) i = " + i + ", Resultado = " + vector[i]/i );
                }
                else{
                    throw new ArithmeticException("Divisão por zero");
                }
                // =============================================================
                System.out.println( "(Ciclo 2) Nao gerou excecao!");
            }
            catch( ArrayIndexOutOfBoundsException e ){
                System.out.println( "(Ciclo 2) ArrayIndexOutOfBoundsException: " + e.getMessage() );
            }
            catch( ArithmeticException e ){
                System.out.println( "(Ciclo 2) ArithmeticException: " + e.getMessage() );
            }
        }
        
        // ========================== SITUAÇÃO 3 ===============================
        // RESULTADO ESPERADO: método(vector, -5)
        // - i=-5 é ímpar, não lança exceção manual
        // - Acesso a v[-5] gera ArrayIndexOutOfBoundsException NATURAL
        // - EXCEÇÃO É TRATADA DENTRO DO MÉTODO (catch interno)
        // - NÃO É PROPAGADA para main → nenhum catch em main executa
        // =====================================================================
        System.out.println( "\n**** SITUACAO 3");
        
        try{
            metodo( vector, -5 ); 
        }
        catch( ArrayIndexOutOfBoundsException e ){
            // NÃO SERÁ EXECUTADO: exceção tratada dentro do método
            System.out.println("ArrayIndexOutOfBoundsException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        
        // ============================== SITUAÇÃO 4 ===========================
        // RESULTADO ESPERADO: método(vector, 0)
        // - i=0 → lança ArithmeticException manual ("Indice 0")
        // - NÃO é capturada no catch interno (só captura IndexOutOfBoundsException)
        // - É PROPAGADA para main
        // - Capturada pelo catch(ArithmeticException) em main
        // =====================================================================
        System.out.println( "\n**** SITUACAO 4");
        
        try{
            metodo( vector, 0 );
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        catch( ArithmeticException e ){
            // SERÁ EXECUTADO: exceção propagada do método
            System.out.println("ArithmeticException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        
        // ========================= SITUAÇÃO 5 ================================
        // RESULTADO ESPERADO: método(vector, 3)
        // - i=3 é ímpar e ≠ 0 → não lança exceção manual
        // - Acesso a v[3] é válido (valor = 40)
        // - Execução NORMAL, sem exceções
        // =====================================================================
        System.out.println( "\n**** SITUACAO 5");
        
        try{
            metodo( vector, 3 ); 
        }
        catch( ArrayIndexOutOfBoundsException e ){
            System.out.println("ArrayIndexOutOfBoundsException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        
        // ======================== SITUAÇÃO 6 =================================
        // RESULTADO ESPERADO: método(vector, 4)
        // - i=4 é par e ≠ 0 → lança IndexOutOfBoundsException manual
        // - Capturada no catch interno do método
        // - TRATADA INTERNAMENTE, não propagada para main
        // - Bloco finally em main executa (imprime vetor)
        // =====================================================================
        System.out.println( "\n**** SITUACAO 6");
        
        try{
            metodo( vector, 4 );  
        }
        catch( ArrayIndexOutOfBoundsException e ){
            // NÃO SERÁ EXECUTADO: exceção tratada dentro do método
            System.out.println("ArrayIndexOutOfBoundsException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        catch( ArithmeticException e ){
            System.out.println("ArithmeticException gerada em metodo() e tratada em main(): " 
                               + e.getMessage() );
        }
        finally{
            // SERÁ EXECUTADO SEMPRE: independente de exceções
            System.out.println( "\nFinally:");
            for( int x : vector )
                System.out.println( x );
        }
    } 
}
