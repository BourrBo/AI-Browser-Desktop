// _CallSettingFrameEncoded @ 14002cbd0

/* Library Function - Single Match
    _CallSettingFrameEncoded
   
   Libraries: Visual Studio 2017 Debug, Visual Studio 2017 Release, Visual Studio 2019 Debug, Visual
   Studio 2019 Release */

void _CallSettingFrameEncoded(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  code *pcVar1;
  
  pcVar1 = (code *)_NLG_Notify();
  (*pcVar1)(param_3);
  FUN_14002c7f0();
  _NLG_Notify();
  return;
}

