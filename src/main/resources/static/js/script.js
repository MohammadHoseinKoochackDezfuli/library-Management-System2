var body=document.getElementsByTagName("body")[0];
body.innerHTML=`
    <div class="pf" id="pfu">
        <div style="display: flex;direction: rtl;">
            <div id="pfur" style="padding-right: 30px;font-weight: 700;">فروشگاه کتاب</div>
            <div id="pful" style="direction: ltr;padding: 0px;">
                <a href="http://localhost:8080/logout"><button class="pfubtn">خروج</button>
                <a href="http://localhost:8080/login"><button class="pfubtn">ورود</button>
                <a href="http://localhost:8080/allProduct"><button class="pfubtn">محصولات</button></a>
                <a href="http://localhost:8080"><button class="pfubtn">خانه</button></a>
            </div>
            <div id="pfures" style="direction: ltr;">
                <button onclick="pfuresclick()" style="background-color: white;border: 2px solid gray;border-radius: 5px;">
                    <div class="pfuresline"></div>
                    <div class="pfuresline"></div>
                    <div class="pfuresline"></div>
                </button>
            </div>
        </div>
        <div id="pfuresmenu" style="overflow: hidden;background-color: white;transition: 1s;position: fixed;left: 0px;width:100%">
            <a href="http://localhost:8080"><button class="pfubtn pfuresbtn">خانه</button></a>
            <a href="http://localhost:8080/allProduct"><button class="pfubtn pfuresbtn">محصولات</button></a>
            <a href="http://localhost:8080/login"><button class="pfubtn pfuresbtn">ورود</button><br></a>
            <a href="http://localhost:8080/logout"><button class="pfubtn pfuresbtn">خروج</button><br></a>
        </div>
    </div>
    <div style="height: 50px;"></div>
    `+body.innerHTML;
body.innerHTML+=`<div style="height: 50px;"></div>
    <div class="pf" id="pfd" style="text-align: center;">محمد حسین کوچک دزفولی-کلاس اسپرینگ بوت</div>
    `;
var pfures=0;
pfuresrefresh();
function pfuresclick()
{
    pfures=1-pfures;
    pfuresrefresh();
}
function pfuresrefresh()
{
    document.getElementById("pfuresmenu").style.height=pfures*160+"px";
}