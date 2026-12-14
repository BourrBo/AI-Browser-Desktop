// FUN_1400071f8 @ 1400071f8

undefined8 * FUN_1400071f8(undefined8 param_1,undefined8 *param_2,int param_3)

{
  char *_Str;
  size_t sVar1;
  
  if (param_3 == 1) {
    sVar1 = 0x15;
    *param_2 = 0;
    param_2[1] = 0;
    param_2[2] = 0;
    param_2[3] = 0;
    _Str = "iostream stream error";
  }
  else {
    _Str = FUN_140024eac(param_3);
    *param_2 = 0;
    param_2[1] = 0;
    param_2[2] = 0;
    param_2[3] = 0;
    sVar1 = strlen(_Str);
  }
  FUN_140001854(param_2,(undefined8 *)_Str,sVar1);
  return param_2;
}

