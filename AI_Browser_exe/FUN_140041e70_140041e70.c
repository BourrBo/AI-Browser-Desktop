// FUN_140041e70 @ 140041e70

void FUN_140041e70(ushort *param_1,undefined4 param_2)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(0x13,"LocaleNameToLCID",(uint *)&DAT_140060c98,(uint *)"LocaleNameToLCID");
  if (pFVar1 == (FARPROC)0x0) {
    FUN_14004d2e4(param_1);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2);
  }
  return;
}

