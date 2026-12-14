// FUN_140041b30 @ 140041b30

void FUN_140041b30(ushort *param_1,LCTYPE param_2,LPWSTR param_3,int param_4)

{
  LCID Locale;
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(8,"GetLocaleInfoEx",(uint *)&DAT_140060be0,(uint *)"GetLocaleInfoEx");
  if (pFVar1 == (FARPROC)0x0) {
    Locale = FUN_140041e70(param_1,0);
    GetLocaleInfoW(Locale,param_2,param_3,param_4);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2,param_3,param_4);
  }
  return;
}

