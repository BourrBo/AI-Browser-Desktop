// FUN_14003d668 @ 14003d668

undefined8 FUN_14003d668(void)

{
  uint uVar1;
  ulonglong uVar2;
  
  LOCK();
  uVar1 = *DAT_1400746b0;
  uVar2 = (ulonglong)uVar1;
  *DAT_1400746b0 = *DAT_1400746b0 - 1;
  UNLOCK();
  if ((uVar1 == 1) && (DAT_1400746b0 != (uint *)&DAT_140071a20)) {
    uVar2 = FUN_1400403b4(DAT_1400746b0);
    DAT_1400746b0 = (uint *)&DAT_140071a20;
  }
  return CONCAT71((int7)(uVar2 >> 8),1);
}

