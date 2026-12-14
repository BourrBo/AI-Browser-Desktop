// __vcrt_FlsFree @ 14002c9c4

/* Library Function - Single Match
    __vcrt_FlsFree
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

void __vcrt_FlsFree(undefined4 param_1)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14002c82c(1,"FlsFree",(uint *)&DAT_14005a5b0,(uint *)"FlsFree");
  if (pFVar1 != (FARPROC)0x0) {
    (*(code *)PTR__guard_dispatch_icall_1400553c0)();
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00014002ca03. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  TlsFree(param_1);
  return;
}

