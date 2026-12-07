package com.homelock.app;
import androidx.biometric.BiometricPrompt; import androidx.biometric.BiometricManager; import androidx.fragment.app.FragmentActivity;
class Auth {
 static void ask(FragmentActivity a, int mode, Runnable ok, Runnable fail){
 int flags=mode==2?32768:mode==1?255|32768:255;
 if(BiometricManager.from(a).canAuthenticate(flags)!=0){android.widget.Toast.makeText(a,"Set up supported device authentication first",1).show();fail.run();return;}
 BiometricPrompt p=new BiometricPrompt(a,a.getMainExecutor(),new BiometricPrompt.AuthenticationCallback(){public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult r){ok.run();} public void onAuthenticationError(int c,CharSequence s){fail.run();}});
 BiometricPrompt.PromptInfo.Builder b=new BiometricPrompt.PromptInfo.Builder().setTitle("HomeLock").setSubtitle("Verify your identity").setAllowedAuthenticators(flags); if(mode==0)b.setNegativeButtonText("Cancel");p.authenticate(b.build());
 }
}
