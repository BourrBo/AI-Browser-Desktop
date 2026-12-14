// __vcrt_FlsGetValue @ 14002ca0c

/* Library Function - Single Match
    __vcrt_FlsGetValue
   
   Library: Visual Studio 2019 Release */

void __vcrt_FlsGetValue(undefined4 param_1)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14002c82c(2,"FlsGetValue",(uint *)&DAT_14005a5c0,(uint *)"FlsGetValue");
  if (pFVar1 != (FARPROC)0x0) {
    (*(code *)PTR__guard_dispatch_icall_1400553c0)();
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00014002ca4b. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  TlsGetValue(param_1);
  return;
}

