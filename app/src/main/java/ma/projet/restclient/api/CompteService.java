package ma.projet.restclient.api;

import ma.projet.restclient.entities.Compte;
import ma.projet.restclient.entities.CompteList;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface CompteService {

    // Récupérer tous les comptes en JSON
    @GET("comptes")
    @Headers("Accept: application/json")
    Call<ComptesResponse> getAllCompteJson();

    // Récupérer tous les comptes en XML
    @GET("comptes")
    @Headers("Accept: application/xml")
    Call<CompteList> getAllCompteXml();

    // Récupérer un compte par son ID
    @GET("comptes/{id}")
    Call<Compte> getCompteById(@Path("id") Long id);

    // Ajouter un nouveau compte
    @POST("comptes")
    @Headers("Content-Type: application/json")
    Call<Compte> addCompte(@Body Compte compte);

    // Mettre à jour un compte existant
    @PUT("comptes/{id}")
    @Headers("Content-Type: application/json")
    Call<Compte> updateCompte(@Path("id") Long id, @Body Compte compte);

    // Supprimer un compte
    @DELETE("comptes/{id}")
    Call<Void> deleteCompte(@Path("id") Long id);

    // Classe pour gérer la réponse HAL de Spring Data REST
    class ComptesResponse {
        private Embedded _embedded;

        public Embedded get_embedded() {
            return _embedded;
        }

        public void set_embedded(Embedded _embedded) {
            this._embedded = _embedded;
        }

        public List<Compte> getComptes() {
            return _embedded != null ? _embedded.comptes : null;
        }

        class Embedded {
            private List<Compte> comptes;

            public List<Compte> getComptes() {
                return comptes;
            }

            public void setComptes(List<Compte> comptes) {
                this.comptes = comptes;
            }
        }
    }
}

