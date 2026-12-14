// FUN_1400418e8 @ 1400418e8

undefined8 FUN_1400418e8(undefined8 param_1)

{
  FARPROC pFVar1;
  undefined8 uVar2;
  
  pFVar1 = FUN_14004172c(0x19,"AppPolicyGetProcessTerminationMethod",(uint *)&DAT_140060cb4,
                         (uint *)"AppPolicyGetProcessTerminationMethod");
  if (pFVar1 != (FARPROC)0x0) {
    uVar2 = (*(code *)PTR__guard_dispatch_icall_1400553c8)(0xfffffffffffffffa,param_1);
    return uVar2;
  }
  return 0xc0000225;
}

