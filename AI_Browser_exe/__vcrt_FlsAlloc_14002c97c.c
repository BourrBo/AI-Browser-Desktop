// __vcrt_FlsAlloc @ 14002c97c

/* Library Function - Single Match
    __vcrt_FlsAlloc
   
   Library: Visual Studio 2019 Release */

void __vcrt_FlsAlloc(undefined8 param_1)

{
  FARPROC pFVar1;
  
  pFVar1 = FUN_14002c82c(0,"FlsAlloc",(uint *)&DAT_14005a598,(uint *)"FlsAlloc");
  if (pFVar1 != (FARPROC)0x0) {
    (*(code *)PTR__guard_dispatch_icall_1400553c0)(param_1);
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x00014002c9ba. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  TlsAlloc();
  return;
}

