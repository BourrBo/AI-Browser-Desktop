// FUN_140041d00 @ 140041d00

void FUN_140041d00(uint param_1,wchar_t *param_2,int param_3,undefined4 param_4)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(0x12,"LCIDToLocaleName",(uint *)&DAT_140060c78,(uint *)"LCIDToLocaleName");
  if (pFVar1 == (FARPROC)0x0) {
    FUN_14004d1fc(param_1,param_2,param_3);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2,param_3,param_4);
  }
  return;
}

