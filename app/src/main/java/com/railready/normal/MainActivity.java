package com.railready.normal;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.webkit.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {
    EditText from,to,date; Spinner cls,quota; TextView status; WebView web;
    String[] classes={"All Classes","1A","2A","3A","3E","CC","EC","SL","2S"};
    String[] quotas={"GENERAL","LADIES","LOWER BERTH/SR.CITIZEN","PERSON WITH DISABILITY","DUTY PASS","PREMIUM TATKAL","TATKAL"};

    @Override public void onCreate(Bundle b){
        super.onCreate(b); setContentView(R.layout.activity_main);
        from=findViewById(R.id.from); to=findViewById(R.id.to); date=findViewById(R.id.date);
        cls=findViewById(R.id.classSpinner); quota=findViewById(R.id.quotaSpinner);
        status=findViewById(R.id.status); web=findViewById(R.id.web);
        cls.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, classes));
        quota.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, quotas));

        WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        s.setUserAgentString(s.getUserAgentString()+" RailReady/0.1");
        web.setWebViewClient(new WebViewClient(){
            @Override public void onPageFinished(WebView v,String url){
                status.setText("IRCTC loaded. Trying authorized form fill...");
                new Handler().postDelayed(()->inject(),900);
                new Handler().postDelayed(()->inject(),2200);
                new Handler().postDelayed(()->inject(),4500);
            }
        });
        findViewById(R.id.start).setOnClickListener(v->startReservation());
    }

    void startReservation(){
        if(from.getText().toString().trim().isEmpty() || to.getText().toString().trim().isEmpty() || date.getText().toString().trim().isEmpty()){
            status.setText("Please enter From, To and Journey Date."); return;
        }
        status.setText("Opening official IRCTC...");
        Intent intent = new Intent(
    Intent.ACTION_VIEW,
    Uri.parse("https://www.irctc.co.in/")
);
startActivity(intent);
    }

    String js(String s){ return s.replace("\\","\\\\").replace("'","\\'").replace("\n"," "); }

    void inject(){
        String f=js(from.getText().toString().trim());
        String t=js(to.getText().toString().trim());
        String d=js(date.getText().toString().trim());
        String c=js(cls.getSelectedItem().toString());
        String q=js(quota.getSelectedItem().toString());

        String script = "(function(){"
        + "const F='"+f+"',T='"+t+"',D='"+d+"',C='"+c+"',Q='"+q+"';"
        + "function fire(e){['input','change','blur'].forEach(x=>e.dispatchEvent(new Event(x,{bubbles:true})));}"
        + "function findText(txt){let els=[...document.querySelectorAll('input,button,[role=combobox],select')];"
        + "return els.find(e=>((e.placeholder||e.getAttribute('aria-label')||e.getAttribute('name')||'').toLowerCase().includes(txt.toLowerCase())));}"
        + "function set(e,v){if(!e)return false; try{let p=e instanceof HTMLInputElement?Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value'):null;"
        + "if(p&&p.set)e.value=v;else e.value=v;fire(e);return true}catch(x){return false}}"
        + "let a=findText('from'),b=findText('to'),dt=findText('date'),cl=findText('class'),qu=findText('quota');"
        + "let ok=set(a,F);ok=set(b,T)||ok;ok=set(dt,D)||ok;"
        + "if(cl&&cl.tagName==='SELECT'){cl.value=C;fire(cl);}"
        + "if(qu&&qu.tagName==='SELECT'){qu.value=Q;fire(qu);}"
        + "window.scrollTo(0,0);"
        + "return {from:!!a,to:!!b,date:!!dt};})()";
        web.evaluateJavascript(script, r -> status.setText("Auto-fill attempt completed. Please verify every field before Search."));
    }
}
