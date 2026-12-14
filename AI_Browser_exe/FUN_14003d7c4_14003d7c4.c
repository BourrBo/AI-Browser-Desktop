// FUN_14003d7c4 @ 14003d7c4

void FUN_14003d7c4(ulonglong param_1)

{
  byte bVar1;
  
  bVar1 = 0x40 - ((byte)DAT_140071348 & 0x3f) & 0x3f;
  DAT_140073f98 = (param_1 >> bVar1 | param_1 << 0x40 - bVar1) ^ DAT_140071348;
  return;
}

