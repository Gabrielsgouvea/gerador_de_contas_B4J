package b4j.example;


import anywheresoftware.b4a.BA;

public class main extends javafx.application.Application{
public static main mostCurrent = new main();

public static BA ba;
static {
		ba = new  anywheresoftware.b4j.objects.FxBA("b4j.example", "b4j.example.main", null);
		ba.loadHtSubs(main.class);
        if (ba.getClass().getName().endsWith("ShellBA")) {
			
			ba.raiseEvent2(null, true, "SHELL", false);
			ba.raiseEvent2(null, true, "CREATE", true, "b4j.example.main", ba);
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}

 
    public static void main(String[] args) {
    	launch(args);
    }
    public void start (javafx.stage.Stage stage) {
        try {
            if (!false)
                System.setProperty("prism.lcdtext", "false");
            anywheresoftware.b4j.objects.FxBA.application = this;
		    anywheresoftware.b4a.keywords.Common.setDensity(javafx.stage.Screen.getPrimary().getDpi());
            anywheresoftware.b4a.keywords.Common.LogDebug("Program started.");
            initializeProcessGlobals();
            anywheresoftware.b4j.objects.Form frm = new anywheresoftware.b4j.objects.Form();
            frm.initWithStage(ba, stage, 500, 500);
            ba.raiseEvent(null, "appstart", frm, (String[])getParameters().getRaw().toArray(new String[0]));
        } catch (Throwable t) {
            BA.printException(t, true);
            System.exit(1);
        }
    }
public static anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4j.objects.JFX _fx = null;
public static anywheresoftware.b4j.objects.Form _mainform = null;
public static anywheresoftware.b4a.objects.B4XViewWrapper.XUI _xui = null;
public static anywheresoftware.b4j.objects.ButtonWrapper _bt_ok = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lbl_cont1 = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lbl_cont2 = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lbl_igual = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lbl_operador = null;
public static anywheresoftware.b4j.objects.TextInputControlWrapper.TextFieldWrapper _txt_result = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lb_erro = null;
public static anywheresoftware.b4j.objects.LabelWrapper _lbl_acerto = null;
public static float _result = 0f;
public static String _operacao = "";
public static int _acertos = 0;
public static int _erros = 0;
public static String  _appstart(anywheresoftware.b4j.objects.Form _form1,String[] _args) throws Exception{
 //BA.debugLineNum = 18;BA.debugLine="Sub AppStart (Form1 As Form, Args() As String)";
 //BA.debugLineNum = 19;BA.debugLine="MainForm = Form1";
_mainform = _form1;
 //BA.debugLineNum = 20;BA.debugLine="MainForm.RootPane.LoadLayout(\"Gerador_de_conta\")";
_mainform.getRootPane().LoadLayout(ba,"Gerador_de_conta");
 //BA.debugLineNum = 21;BA.debugLine="MainForm.Show";
_mainform.Show();
 //BA.debugLineNum = 23;BA.debugLine="MainForm.WindowWidth = 315";
_mainform.setWindowWidth(315);
 //BA.debugLineNum = 24;BA.debugLine="MainForm.WindowHeight = 200";
_mainform.setWindowHeight(200);
 //BA.debugLineNum = 26;BA.debugLine="Sortear";
_sortear();
 //BA.debugLineNum = 27;BA.debugLine="End Sub";
return "";
}
public static String  _bt_ok_click() throws Exception{
 //BA.debugLineNum = 28;BA.debugLine="Sub bt_ok_Click";
 //BA.debugLineNum = 29;BA.debugLine="If txt_result.Text = result Then";
if ((_txt_result.getText()).equals(BA.NumberToString(_result))) { 
 //BA.debugLineNum = 30;BA.debugLine="acertos = acertos + 1";
_acertos = (int) (_acertos+1);
 //BA.debugLineNum = 31;BA.debugLine="lbl_acerto.Text = acertos";
_lbl_acerto.setText(BA.NumberToString(_acertos));
 }else {
 //BA.debugLineNum = 33;BA.debugLine="erros = erros + 1";
_erros = (int) (_erros+1);
 //BA.debugLineNum = 34;BA.debugLine="lb_erro.Text = erros";
_lb_erro.setText(BA.NumberToString(_erros));
 };
 //BA.debugLineNum = 36;BA.debugLine="Sortear";
_sortear();
 //BA.debugLineNum = 37;BA.debugLine="End Sub";
return "";
}

private static boolean processGlobalsRun;
public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 1;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 2;BA.debugLine="Private fx As JFX";
_fx = new anywheresoftware.b4j.objects.JFX();
 //BA.debugLineNum = 3;BA.debugLine="Private MainForm As Form";
_mainform = new anywheresoftware.b4j.objects.Form();
 //BA.debugLineNum = 4;BA.debugLine="Private xui As XUI";
_xui = new anywheresoftware.b4a.objects.B4XViewWrapper.XUI();
 //BA.debugLineNum = 5;BA.debugLine="Private bt_ok As Button";
_bt_ok = new anywheresoftware.b4j.objects.ButtonWrapper();
 //BA.debugLineNum = 6;BA.debugLine="Private lbl_cont1 As Label";
_lbl_cont1 = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 7;BA.debugLine="Private lbl_cont2 As Label";
_lbl_cont2 = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 8;BA.debugLine="Private lbl_igual As Label";
_lbl_igual = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 9;BA.debugLine="Private lbl_operador As Label";
_lbl_operador = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 10;BA.debugLine="Private txt_result As TextField";
_txt_result = new anywheresoftware.b4j.objects.TextInputControlWrapper.TextFieldWrapper();
 //BA.debugLineNum = 11;BA.debugLine="Private lb_erro As Label";
_lb_erro = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 12;BA.debugLine="Private lbl_acerto As Label";
_lbl_acerto = new anywheresoftware.b4j.objects.LabelWrapper();
 //BA.debugLineNum = 13;BA.debugLine="Dim result As Float";
_result = 0f;
 //BA.debugLineNum = 14;BA.debugLine="Dim operacao As String";
_operacao = "";
 //BA.debugLineNum = 15;BA.debugLine="Dim acertos As Int";
_acertos = 0;
 //BA.debugLineNum = 16;BA.debugLine="Dim erros As Int";
_erros = 0;
 //BA.debugLineNum = 17;BA.debugLine="End Sub";
return "";
}
public static String  _sortear() throws Exception{
 //BA.debugLineNum = 76;BA.debugLine="Sub Sortear";
 //BA.debugLineNum = 77;BA.debugLine="lbl_cont1.Text = Rnd(0, 10)";
_lbl_cont1.setText(BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (0),(int) (10))));
 //BA.debugLineNum = 78;BA.debugLine="lbl_cont2.Text = Rnd(0, 10)";
_lbl_cont2.setText(BA.NumberToString(anywheresoftware.b4a.keywords.Common.Rnd((int) (0),(int) (10))));
 //BA.debugLineNum = 80;BA.debugLine="Select Rnd(0,3)";
switch (BA.switchObjectToInt(anywheresoftware.b4a.keywords.Common.Rnd((int) (0),(int) (3)),(int) (0),(int) (1),(int) (2))) {
case 0: {
 //BA.debugLineNum = 82;BA.debugLine="result = lbl_cont1.Text - lbl_cont2.Text";
_result = (float) ((double)(Double.parseDouble(_lbl_cont1.getText()))-(double)(Double.parseDouble(_lbl_cont2.getText())));
 //BA.debugLineNum = 83;BA.debugLine="lbl_operador.Text = \"-\"";
_lbl_operador.setText("-");
 break; }
case 1: {
 //BA.debugLineNum = 85;BA.debugLine="result = lbl_cont1.Text + lbl_cont2.Text";
_result = (float) ((double)(Double.parseDouble(_lbl_cont1.getText()))+(double)(Double.parseDouble(_lbl_cont2.getText())));
 //BA.debugLineNum = 86;BA.debugLine="lbl_operador.Text = \"+\"";
_lbl_operador.setText("+");
 break; }
case 2: {
 //BA.debugLineNum = 88;BA.debugLine="result = lbl_cont1.Text * lbl_cont2.Text";
_result = (float) ((double)(Double.parseDouble(_lbl_cont1.getText()))*(double)(Double.parseDouble(_lbl_cont2.getText())));
 //BA.debugLineNum = 89;BA.debugLine="lbl_operador.Text = \"*\"";
_lbl_operador.setText("*");
 break; }
default: {
 //BA.debugLineNum = 91;BA.debugLine="result = lbl_cont1.Text / lbl_cont2.Text";
_result = (float) ((double)(Double.parseDouble(_lbl_cont1.getText()))/(double)(double)(Double.parseDouble(_lbl_cont2.getText())));
 //BA.debugLineNum = 92;BA.debugLine="lbl_operador.Text = \"/\"";
_lbl_operador.setText("/");
 break; }
}
;
 //BA.debugLineNum = 94;BA.debugLine="End Sub";
return "";
}
public static String  _txt_result_textchanged(String _old,String _new) throws Exception{
String _text = "";
String _numericpart = "";
 //BA.debugLineNum = 39;BA.debugLine="Sub txt_result_TextChanged (Old As String, New As";
 //BA.debugLineNum = 41;BA.debugLine="Dim text As String = New";
_text = _new;
 //BA.debugLineNum = 44;BA.debugLine="text = Regex.Replace(\"[^0-9\\-]\", text, \"\")";
_text = anywheresoftware.b4a.keywords.Common.Regex.Replace("[^0-9\\-]",_text,"");
 //BA.debugLineNum = 47;BA.debugLine="If text.IndexOf(\"-\") > 0 Then";
if (_text.indexOf("-")>0) { 
 //BA.debugLineNum = 48;BA.debugLine="text = text.Replace(\"-\", \"\")";
_text = _text.replace("-","");
 };
 //BA.debugLineNum = 52;BA.debugLine="If text.LastIndexOf(\"-\") > 0 Then";
if (_text.lastIndexOf("-")>0) { 
 //BA.debugLineNum = 53;BA.debugLine="text = text.Replace(\"-\", \"\")";
_text = _text.replace("-","");
 };
 //BA.debugLineNum = 57;BA.debugLine="Dim numericPart As String = text.Replace(\"-\", \"\")";
_numericpart = _text.replace("-","");
 //BA.debugLineNum = 58;BA.debugLine="If numericPart.Length > 5 Then";
if (_numericpart.length()>5) { 
 //BA.debugLineNum = 59;BA.debugLine="numericPart = numericPart.SubString2(0, 5)";
_numericpart = _numericpart.substring((int) (0),(int) (5));
 };
 //BA.debugLineNum = 62;BA.debugLine="If text.StartsWith(\"-\") Then";
if (_text.startsWith("-")) { 
 //BA.debugLineNum = 63;BA.debugLine="text = \"-\" & numericPart";
_text = "-"+_numericpart;
 }else {
 //BA.debugLineNum = 65;BA.debugLine="text = numericPart";
_text = _numericpart;
 };
 //BA.debugLineNum = 69;BA.debugLine="If text <> New Then";
if ((_text).equals(_new) == false) { 
 //BA.debugLineNum = 70;BA.debugLine="txt_result.Text = text";
_txt_result.setText(_text);
 //BA.debugLineNum = 71;BA.debugLine="txt_result.SetSelection(text.Length, text.Length";
_txt_result.SetSelection(_text.length(),_text.length());
 };
 //BA.debugLineNum = 74;BA.debugLine="End Sub";
return "";
}
}
