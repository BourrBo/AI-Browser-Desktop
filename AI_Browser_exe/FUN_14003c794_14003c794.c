// FUN_14003c794 @ 14003c794

ulonglong FUN_14003c794(void)

{
  byte bVar1;
  ulonglong uVar2;
  
  __acrt_lock(0);
  bVar1 = (byte)DAT_140071348 & 0x3f;
  uVar2 = DAT_140073d28 ^ DAT_140071348;
  __acrt_unlock(0);
  return uVar2 >> bVar1 | uVar2 << 0x40 - bVar1;
}

