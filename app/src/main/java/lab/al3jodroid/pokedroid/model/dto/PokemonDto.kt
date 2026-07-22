package lab.al3jodroid.pokedroid.model.dto

import com.google.gson.annotations.SerializedName

/**
 * Data Transfer Object (DTO) representing the detailed information of a Pokémon.
 * This class is used to deserialize responses from the PokeAPI.
 */
data class PokemonDto(
    /**
     * The identifier for this Pokémon resource.
     */
    @SerializedName("id") 
    val id: Int?,
    
    /**
     * The name for this Pokémon resource.
     */
    @SerializedName("name") 
    val name: String?,
    
    /**
     * A list of details showing the types this Pokémon has.
     * The API returns a 'types' array containing wrappers with slot and type info.
     */
    @SerializedName("types") 
    val types: List<PokemonTypeDto>?,
    
    /**
     * A list of details showing the moves this Pokémon can learn.
     * The API returns a 'moves' array containing wrappers with move info.
     */
    @SerializedName("moves") 
    val moves: List<PokemonMoveDto>?
)

/**
 * DTO representing the relation between a Pokémon and its type.
 */
data class PokemonTypeDto(
    /**
     * The order the Pokémon's types are listed in.
     */
    @SerializedName("slot")
    val slot: Int?,
    
    /**
     * The type details containing the name and URL of the type resource.
     */
    @SerializedName("type")
    val type: NamedApiResourceDto?
)

/**
 * DTO representing a move slot of a Pokémon.
 */
data class PokemonMoveDto(
    /**
     * The move details containing the name and URL of the move resource.
     */
    @SerializedName("move")
    val move: NamedApiResourceDto?
)

/**
 * A reusable DTO for API resources that have a name and a URL.
 * PokeAPI heavily relies on this structure for nested resources to link
 * to details endpoints.
 */
data class NamedApiResourceDto(
    /**
     * The name of the referenced resource.
     */
    @SerializedName("name")
    val name: String?,
    
    /**
     * The URL of the referenced resource.
     */
    @SerializedName("url")
    val url: String?
)