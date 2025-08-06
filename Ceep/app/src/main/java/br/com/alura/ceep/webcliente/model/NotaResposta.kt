package br.com.alura.ceep.webcliente.model

import br.com.alura.ceep.model.Nota
import com.squareup.moshi.JsonClass
import java.util.UUID

@JsonClass(generateAdapter = true)
class NotaResposta(
    val id: String?,
    val titulo: String?,
    val descricao: String?,
    val imagem: String?
) {

    val nota: Nota
        get() = Nota(
            id = id ?: UUID.randomUUID().toString(),
            titulo = titulo ?: "",
            descricao = descricao ?: "",
            imagem = imagem ?: ""
        )

}