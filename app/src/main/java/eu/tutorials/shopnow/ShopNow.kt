package eu.tutorials.shopnow

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class shoppingitem(val id:Int,
                        var name:String,
                        var fquantity:String,
                        var isEditing:Boolean=false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun shoppinglistapp()
{
    var sitems by remember { mutableStateOf(listOf< shoppingitem>()) }
    var showdialog by remember { mutableStateOf(false) }
    var itenmame by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize() ,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {showdialog=true}
            ,modifier= Modifier.align(Alignment.CenterHorizontally)) {
//            val doublenumber:(Int) ->Int ={ it*2}(lambda function come variable.
            Text(text ="Add Item")
        }
        LazyColumn(modifier= Modifier
            .fillMaxSize()
            .padding(16.dp))
        {
            items(sitems){
//                shoppinglistitem(it,{},{})
                item ->
                if(item.isEditing){
                    shoppingitemeditor(item =item , onEditClick = {
                        editedname,editedquantity ->sitems=sitems.map{it.copy(isEditing = false)}
                        val editeditem=sitems.find { it.id ==item.id }
                        editeditem?.let {
                            it.name=editedname
                            it.fquantity=editedquantity.toString()
                        }
                    })
                }else{
                    shoppinglistitem(item =item ,
                        onEditClick = {
                        //finding out which item we are editing and changing "isediting boolean" to true
                        sitems=sitems.map{it.copy(isEditing = (it.id==item.id)
                        )
                        }
                    },
                        onDeleteClick = {sitems=sitems-item}
                    )
                }
            }
        }
    }
    if(showdialog)
    {
        AlertDialog(onDismissRequest = {showdialog=false},
            confirmButton = {
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                                horizontalArrangement = Arrangement.SpaceBetween) {
                                Button(onClick = {
                                    if(itenmame.isNotBlank()){
                                        val newitem=shoppingitem(
                                            id= (sitems.size)+1,
                                            name=itenmame,
                                            fquantity = quantity,
                                        )
                                        sitems = sitems+newitem
                                        showdialog=false
                                        itenmame=""
                                        quantity = ""
                                    }
                                }) {
                                    Text(text = "Add")
                                }
                                Button(onClick = { showdialog=false }) {
                                    Text(text = "Cancel")
                                }
                            }
            },
            title = {Text(text = "Add Shopping Item")},
                    text={
                         Column {
                             OutlinedTextField(
                                 value =itenmame ,
                                 onValueChange = {itenmame=it},
                                 singleLine =true,
                                 label={Text("NAME:")},
                                 modifier= Modifier
                                     .fillMaxWidth()
                                     .padding(8.dp)
                                 )
                             OutlinedTextField(
                                 value =quantity ,
                                 onValueChange = {quantity=it},
                                 singleLine =true,
                                 label={Text("QTY:")},
                                 modifier= Modifier
                                     .fillMaxWidth()
                                     .padding(8.dp)
                             )
                         }
                    }
        )
        }
    }

@Composable
fun shoppingitemeditor(item:shoppingitem,onEditClick: (String,Int)->Unit){
    var editedname by remember{ mutableStateOf(item.name) }
    var editedquantity by remember{ mutableStateOf(item.fquantity) }
    var isediting by remember{ mutableStateOf(item.isEditing) }
    Row(modifier= Modifier
        .fillMaxWidth()
        .background(Color.White)
        .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly)
    {
        Column {
            BasicTextField(value = editedname,
                onValueChange = {editedname=it},
                singleLine =true,
                modifier = Modifier
                    .wrapContentSize()
                    .padding(8.dp))
            BasicTextField(value = editedquantity,
                onValueChange = {editedquantity=it},
                singleLine =true,
                modifier = Modifier
                    .wrapContentSize()
                    .padding(8.dp))
        }
        Button(onClick = { isediting=false
        onEditClick(editedname,editedquantity.toIntOrNull()?:1)}) {
            Text("Save")
        }
    }

}

@Composable
fun shoppinglistitem(
    item:shoppingitem,
    onEditClick:() ->Unit,
    onDeleteClick:() ->Unit ){
    Row(modifier= Modifier
        .padding(8.dp)
        .fillMaxWidth()
        .border(
            border = BorderStroke(4.dp, Color(0xFF165210)),
            shape = RoundedCornerShape(20)
        ), horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = item.name, modifier = Modifier.padding(8.dp))
        Text(text ="QTY:${item.fquantity}", modifier = Modifier.padding(8.dp))
//        Spacer(modifier = Modifier.width(20.dp))
        Row(modifier=Modifier.padding(8.dp)){
            IconButton(onClick =onEditClick) {
                Icon(imageVector = Icons.Default.Edit,contentDescription = null)
            }
            IconButton(onClick =onDeleteClick) {
                Icon(imageVector = Icons.Default.Delete,contentDescription = null)
            }
        }
    }
}