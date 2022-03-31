package com.example.kotlin.classAndInterface.eg

import com.example.kotlin.bean.Repository
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import java.io.File

/**
 * Created by liule on 2020/7/27.
 *----2020/7/27-------liule----xxxxxxxxx--
 *
 *
 */
interface GetRepoApi{
    @GET("repos/{owner}/{repo}")
    fun getRepo(@Path("owner")owner:String,@Path("repo")repo:String): Call<Repository>
}

fun main(){
    val request = Retrofit.Builder().baseUrl("https://api.github.com")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(GetRepoApi::class.java)//retrofit 的代码使用java实现的，这里要使用接口对应java平台的类

    val result = request.getRepo("JetBrains", "Kotlin").execute()
    val repository = result.body()
    if(repository == null){
//        println("Errorcode${result.code()},ErrorMsg${result.message()}")
    }else{
        println("${repository.name}")
        println("${repository.stargazers_count}")
        println("${repository.git_url}")
    }

    File("test.html").writeText(
        """
            <html>
                <title> <a href = "${repository?.git_url}"> The is kotlin Repository</a></title>
            
                <p><h4>${repository?.name} </h4></p>
                <p><h4>${repository?.stargazers_count} </h4></p>
            </html>
            
        """.trimIndent()
    )
    File("test.html").writer().buffered().use {
        it.write("")
    }

}