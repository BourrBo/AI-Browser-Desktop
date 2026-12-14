// FUN_14000f994 @ 14000f994

undefined8 * FUN_14000f994(longlong param_1,undefined8 *param_2)

{
  char *_Str;
  size_t sVar1;
  
  _Str = *(char **)(param_1 + 0x10);
  *param_2 = 0;
  param_2[1] = 0;
  param_2[2] = 0;
  param_2[3] = 0;
  sVar1 = strlen(_Str);
  FUN_140001854(param_2,(undefined8 *)_Str,sVar1);
  return param_2;
}

