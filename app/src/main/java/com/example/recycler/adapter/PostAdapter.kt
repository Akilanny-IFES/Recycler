package com.example.recycler.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.recycler.data.model.Post
import com.example.recycler.databinding.PostItemBinding

class PostAdapter (
    var postList:List<Post>
): RecyclerView.Adapter<PostAdapter.MyViewHolder>(){


    //Método que cria a visualização de cada item da lista quando ela precisa ser exibida na tela.
    //Esse método não preenche os dados no item. Ele apenas infla o layout do xml que reresenta cada item

    override fun onCreateViewHolder(
        parent: ViewGroup,//item visual na lista
        viewType: Int //posição do item na lista
    ): MyViewHolder {
        val view = PostItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        //item visual criado
        return MyViewHolder(view)
    }



    override fun onBindViewHolder(
        holder: MyViewHolder,//item visual da lista
        position: Int//posição do item na lista
    ) {
        val post = postList[position]
        holder.binding.texttitle.text = post.description

    }

    override fun getItemCount()= postList.size
    }

    inner class MyViewHolder(val binding: PostItemBinding): RecyclerView.ViewHolder(binding.root){

    }
}

