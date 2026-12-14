// FUN_140041c2c @ 140041c2c

void FUN_140041c2c(LPCRITICAL_SECTION param_1,DWORD param_2,undefined4 param_3)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(0xf,"InitializeCriticalSectionEx",(uint *)&DAT_140060c38,
                         (uint *)&DAT_140060c40);
  if (pFVar1 == (FARPROC)0x0) {
    InitializeCriticalSectionAndSpinCount(param_1,param_2);
  }
  else {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1,param_2,param_3);
  }
  return;
}

