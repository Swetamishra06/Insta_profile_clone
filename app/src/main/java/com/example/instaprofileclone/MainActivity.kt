package com.example.instaprofileclone


import android.os.Bundle
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.items

import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.ConstraintSet
import androidx.constraintlayout.compose.Dimension


var backImageId = R.drawable.back_arrow
var optionImageId = R.drawable.dots
var profileImageId = R.drawable.woman_profile
var accountButtonImageId = R.drawable.account
var house = R.drawable.house
var party = R.drawable.party
var wedding = R.drawable.wedding
var bride = R.drawable.bride

var squareImage = R.drawable.square

var reelsImage = R.drawable.reels
var bookImage = R.drawable.book_gray
var profileMarkImage = R.drawable.contact_page


var font_family = FontFamily(
    Font(R.font.custom_font, FontWeight.Bold),
    Font(R.font.arial, FontWeight.ExtraLight)
)

val newArray = arrayListOf(party, house, wedding, bride)


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Profile(backImageId, optionImageId, profileImageId, accountButtonImageId, newArray)

        }
    }

    @Preview
    @Composable
    fun ProfilePreview() {

        Profile(backImageId, optionImageId, profileImageId, accountButtonImageId, newArray)

    }

    @Composable
    fun Profile(
        backImage: Int,
        optionImage: Int,
        profileImage: Int,
        accountButtonImageId: Int,
        array: ArrayList<Int>
    ) {

        val context = LocalContext.current

        val constraints = ConstraintSet {
            val backImage = createRefFor("back")
            val username = createRefFor("username")
            val optionImage = createRefFor("option")
            val profileImage = createRefFor("profile")
            val postCount = createRefFor("postCount")
            val postString = createRefFor("postString")
            val followersCount = createRefFor("followersCount")
            val followersString = createRefFor("followersString")
            val followingCount = createRefFor("followingCount")
            val followingString = createRefFor("followingString")
            val name = createRefFor("name")
            val occupation = createRefFor("occupation")
            val moreAbout = createRefFor("moreAbout")
            val description = createRefFor("description")
            val followButton = createRefFor("followButton")
            val messageButton = createRefFor("message")
            val emailButton = createRefFor("email")
            val accountButton = createRefFor("accountButton")
            val highlight = createRefFor("highlight")
            val divider = createRefFor("divider")
            val reel = createRefFor("reel")
            val square = createRefFor("square")
            val bookmark = createRefFor("bookMark")
            val profileMark = createRefFor("profileMark")
            val lazyVerticalGrid = createRefFor("lazyVerticalGrid")



            constrain(backImage) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
                height = Dimension.value(15.dp)
                width = Dimension.value(15.dp)
            }
            constrain(username) {
                top.linkTo(backImage.top)
                start.linkTo(backImage.start)
                end.linkTo(optionImage.end)
                bottom.linkTo(backImage.bottom)

            }
            constrain(optionImage) {
                top.linkTo(parent.top)
                end.linkTo(parent.end, margin = 10.dp)
                width = Dimension.value(20.dp)
                height = Dimension.value(20.dp)
            }
            constrain(profileImage) {

                top.linkTo(backImage.bottom, margin = 40.dp)
                start.linkTo(backImage.start, margin = 5.dp)
                width = Dimension.value(90.dp)
                height = Dimension.value(90.dp)
            }
            constrain(postCount) {
                top.linkTo(profileImage.top, margin = 10.dp)
                start.linkTo(postString.start)
                end.linkTo(postString.end)
                width = Dimension.wrapContent
                height = Dimension.wrapContent
            }
            constrain(followersCount) {
                top.linkTo(postCount.top)
                start.linkTo(followersString.start)
                end.linkTo(followersString.end)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(followingCount) {
                top.linkTo(followersCount.top)
                start.linkTo(followingString.start)
                end.linkTo(followingString.end)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(postString) {
                top.linkTo(postCount.bottom)
                start.linkTo(profileImage.end, margin = 30.dp)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(followersString) {
                top.linkTo(followersCount.bottom)
                start.linkTo(postString.end, margin = 20.dp)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(followingString) {
                top.linkTo(followingCount.bottom)
                start.linkTo(followersString.end, margin = 20.dp)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(name) {
                top.linkTo(profileImage.bottom, margin = 5.dp)
                start.linkTo(profileImage.start, margin = 4.dp)
                end.linkTo(profileImage.end)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(occupation) {
                top.linkTo(name.bottom, margin = 2.dp)
                start.linkTo(name.start)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(moreAbout) {
                top.linkTo(occupation.bottom, margin = 2.dp)
                start.linkTo(occupation.start)
                width = Dimension.wrapContent
                height = Dimension.wrapContent

            }
            constrain(description) {
                top.linkTo(moreAbout.bottom, margin = 2.dp)
                start.linkTo(moreAbout.start)
                width = Dimension.wrapContent
                height = Dimension.wrapContent


            }
            constrain(followButton) {
                width = Dimension.wrapContent
                height = Dimension.wrapContent
                top.linkTo(description.bottom, margin = 15.dp)
                start.linkTo(parent.start, margin = 10.dp)

            }
            constrain(messageButton) {
                width = Dimension.wrapContent
                height = Dimension.wrapContent
                top.linkTo(followButton.top)
                start.linkTo(followButton.end, margin = 5.dp)

            }
            constrain(emailButton) {
                width = Dimension.wrapContent
                height = Dimension.wrapContent
                top.linkTo(messageButton.top)
                start.linkTo(messageButton.end,margin = 5.dp)

            }
            constrain(accountButton) {
                width = Dimension.wrapContent
                height = Dimension.wrapContent
                top.linkTo(emailButton.top)
                start.linkTo(emailButton.end, margin = 10.dp)
                end.linkTo(parent.end, margin = 10.dp)
            }
            constrain(highlight) {
                top.linkTo(followButton.bottom, margin = 20.dp)
                start.linkTo(parent.start, 10.dp)
                height = Dimension.value(110.dp)
                width = Dimension.fillToConstraints
            }
            constrain(square) {
                top.linkTo(highlight.bottom)
                start.linkTo(parent.start)
                end.linkTo(reel.start)

            }
            constrain(reel) {
                top.linkTo(square.top)
                start.linkTo(square.end)
                end.linkTo(bookmark.start)


            }
            constrain(bookmark) {
                top.linkTo(reel.top)
                start.linkTo(reel.end)
                end.linkTo(profileMark.start)

            }
            constrain(profileMark) {
                top.linkTo(bookmark.top)
                start.linkTo(bookmark.end)
                end.linkTo(parent.end)
            }
            constrain(divider) {
                top.linkTo(square.bottom, margin = 6.dp)
                start.linkTo(parent.start)
                width = Dimension.percent(0.3f)

            }
            constrain(lazyVerticalGrid) {
                top.linkTo(divider.bottom)

            }
        }
        ConstraintLayout(
            constraints,
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(backImage),
                contentScale = ContentScale.Crop,
                contentDescription = "back_arrow",
                modifier = Modifier
                    .layoutId("back")
                    .offset(10.dp, 25.dp)
            )
            Text(
                modifier = Modifier
                    .layoutId("username")
                    .offset(0.dp, 25.dp),
                text = "jones_vicStyle",
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp,


                    )
            )
            Image(
                painter = painterResource(optionImage),
                contentScale = ContentScale.Crop,
                contentDescription = " option",
                modifier = Modifier
                    .layoutId("option")
                    .offset(0.dp, 25.dp).width(30.dp).height(20.dp)
                    .padding(0.dp, 0.dp, 10.dp, 0.dp)
            )
            Box(
                modifier = Modifier
                    .layoutId("profile")
                    .clip(CircleShape)
                    .size(70.dp)
                    .border(2.dp, color = Color.Red, CircleShape)
            ) {
                Image(
                    painter = painterResource(profileImage),
                    contentScale = ContentScale.Crop,
                    contentDescription = "profile picture",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp)
                        .clip(CircleShape)


                )
            }
            Text(
                modifier = Modifier
                    .layoutId("postCount")
                    .offset(10.dp, 10.dp),
                text = "3022",
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier
                    .layoutId("followersCount")
                    .offset(10.dp, 10.dp),
                text = "67.6k",
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier
                    .layoutId("followingCount")
                    .offset(10.dp, 10.dp),
                text = "2,454",
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier
                    .layoutId("postString")
                    .offset(10.dp, 10.dp),
                text = "Posts",
                style = TextStyle(
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier
                    .layoutId("followersString")
                    .offset(10.dp, 10.dp),
                text = "Followers",
                style = TextStyle(
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier
                    .layoutId("followingString")
                    .offset(10.dp, 10.dp),
                text = "Following",
                style = TextStyle(
                    color = Color.DarkGray,
                    fontWeight = FontWeight.Bold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Text(
                modifier = Modifier.layoutId("name"),
                text = "Vic Jones",
                style = TextStyle(
                    color = Color.Black,
                    fontWeight = FontWeight.ExtraBold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 15.sp
                )
            )
            Text(
                modifier = Modifier.layoutId("occupation"),
                text = "Digital marketer",
                style = TextStyle(
                    color = Color.Gray,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = FontStyle.Normal,
                    fontSize = 14.sp
                )
            )
            Column(modifier = Modifier.layoutId("moreAbout")) {


                val style = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = Color.Black,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal
                        )
                    ) {
                        append("Founder ")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF3975DC),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal,

                            )
                    ) {
                        append("@blackgirlsmoke")
                    }
                    append(" & ")
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF3975DC),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal,

                            )
                    ) {
                        append("@gooddayfloor")
                    }

                }
                Text(text = style)
            }
            Column(modifier = Modifier.layoutId("description")) {
                Text(

                    text = "Sustainable fashion, clean beauty, wellness, ecotravel- ",
                    style = TextStyle(
                        color = Color(0xFF232323),
                        fontWeight = FontWeight.SemiBold,
                        fontStyle = FontStyle.Normal,
                        fontSize = 14.sp
                    )
                )
                val style = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF232323),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal
                        )
                    ) {
                        append("nature lover....")
                    }
                    withStyle(
                        style = SpanStyle(
                            color = Color.Gray,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontStyle = FontStyle.Normal,

                            )
                    ) {
                        append("more")
                    }
                }
                Text(text = style)

            }
            Button(
                modifier = Modifier
                    .layoutId("followButton")
                    .background(color = Color(0xFF3975dc), shape = RoundedCornerShape(10.dp))
                    .border(
                        color = Color(0xFF3975dc), width = 1.dp,
                        shape = RoundedCornerShape(10.dp)
                    ).width(100.dp).height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color(0xFF3975dc)
                ),

                onClick = {
                    Toast.makeText(context, " button is clicked", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(
                    "Follow", style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            Button(
                modifier = Modifier
                    .layoutId("message")
                    .background(color = Color.LightGray, shape = RoundedCornerShape(10.dp))
                    .border(
                        color = Color.LightGray, width = 1.dp,
                        shape = RoundedCornerShape(10.dp)
                    ).height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.LightGray
                ),
                onClick = {
                    Toast.makeText(context, " button is clicked", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(
                    "Message", style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            Button(
                modifier = Modifier
                    .layoutId("email")
                    .background(color = Color.LightGray, shape = RoundedCornerShape(10.dp))
                    .border(
                        color = Color.LightGray, width = 1.dp,
                        shape = RoundedCornerShape(10.dp)
                    ).height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.LightGray

                ),
                onClick = {
                    Toast.makeText(context, " button is clicked", Toast.LENGTH_SHORT).show()
                }
            ) {
                Text(
                    "Email", style = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                )
            }
            Button(
                modifier = Modifier
                    .layoutId("accountButton")
                    .background(color = Color.LightGray, shape = RoundedCornerShape(10.dp))
                    .border(
                        color = Color.LightGray, width = 1.dp,
                        shape = RoundedCornerShape(10.dp)
                    ).height(40.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Black,
                    containerColor = Color.LightGray

                ),
                onClick = {
                    Toast.makeText(context, " button is clicked", Toast.LENGTH_SHORT).show()
                }
            ) {
                Image(
                    painter = painterResource(accountButtonImageId),
                    contentScale = ContentScale.Inside,
                    contentDescription = "account button",


                )
            }
            val cards = getCards()
            LazyRow(modifier = Modifier.layoutId("highlight")) {
                items(cards) { card ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .width(IntrinsicSize.Min)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(70.dp)
                                .clip(CircleShape)
                                .border(2.dp, Color.LightGray, CircleShape)
                        ) {
                            Image(
                                painter = painterResource(id = card.image),
                                contentDescription = card.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(5.dp)
                                    .clip(CircleShape)
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = card.name,
                            style = TextStyle(
                                color = Color.DarkGray,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
            Image(
                painter = painterResource(squareImage),
                contentScale = ContentScale.Crop,
                contentDescription = "square",
                modifier = Modifier
                    .size(30.dp)
                    .layoutId("square")
            )
            Image(
                painter = painterResource(reelsImage),
                contentScale = ContentScale.Crop,
                contentDescription = "reel",
                modifier = Modifier
                    .size(30.dp)
                    .layoutId("reel")
            )
            Image(
                painter = painterResource(bookImage),
                contentScale = ContentScale.Crop,
                contentDescription = "bookMark",
                modifier = Modifier
                    .size(30.dp)
                    .layoutId("bookMark")
            )
            Image(
                painter = painterResource(profileMarkImage),
                contentScale = ContentScale.Crop,
                contentDescription = "profile",
                modifier = Modifier
                    .size(31.dp)
                    .layoutId("profileMark")
            )

            Divider(modifier = Modifier.layoutId("divider"), thickness = 1.dp, color = Color.Black)
            val posts = getPost()

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.layoutId("lazyVerticalGrid")

            )
            {
                items(posts) { post ->


                    Box {

                        Image(
                            painter = painterResource(id = post.images),
                            contentDescription = null,
                            modifier = Modifier
                                .aspectRatio(1f)
                                .fillMaxWidth()
                                .border(color = Color.White, width = 1.dp),
                            contentScale = ContentScale.Crop

                        )

                        Image(
                            painter = painterResource(post.indication),
                            contentDescription = null,
                            modifier = Modifier
                                .align(Alignment.TopEnd).size(22.dp)
                                .padding(0.dp, 4.dp, 7.dp, 0.dp)
                        )
                    }

                }
            }


        }


    }

    data class listOfCards(var image: Int, var name: String)

    data class listOfPost(var images: Int, var indication: Int)

    fun getPost(): MutableList<listOfPost> {
        val lists = mutableListOf<listOfPost>()

        lists.add(listOfPost(R.drawable.post1, R.drawable.push))
        lists.add(listOfPost(R.drawable.post2, R.drawable.push))
        lists.add(listOfPost(R.drawable.post3, R.drawable.copy))
        lists.add(listOfPost(R.drawable.temple, R.drawable.reels))
        lists.add(listOfPost(R.drawable.post5, R.drawable.copy))
        lists.add(listOfPost(R.drawable.post6, R.drawable.reels))
        lists.add(listOfPost(R.drawable.post7, R.drawable.push))
        lists.add(listOfPost(R.drawable.post8, R.drawable.copy))
        lists.add(listOfPost(R.drawable.post4, R.drawable.reels))

 return lists
    }

    fun getCards(): MutableList<listOfCards> {
        val list = mutableListOf<listOfCards>()

        list.add(listOfCards(R.drawable.party, " club night"))
        list.add(listOfCards(R.drawable.house, " Ooty "))
        list.add(listOfCards(R.drawable.wedding, " Wedding "))
        list.add(listOfCards(R.drawable.bride, "Favourite"))
        list.add(listOfCards(R.drawable.temple, " Temple "))
        list.add(listOfCards(R.drawable.oceans, "Beach"))

        return list


    }


}