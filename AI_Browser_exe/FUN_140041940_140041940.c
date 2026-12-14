// FUN_140041940 @ 140041940

undefined8 FUN_140041940(void)

{
  FARPROC pFVar1;
  undefined8 uVar2;
  
  pFVar1 = FUN_14004172c(0,"AreFileApisANSI",(uint *)&DAT_140060b78,(uint *)&DAT_140060b7c);
  if (pFVar1 != (FARPROC)0x0) {
    uVar2 = (*(code *)PTR__guard_dispatch_icall_1400553c8)();
    return uVar2;
  }
  return 1;
}

