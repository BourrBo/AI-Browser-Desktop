// FUN_14003b8a4 @ 14003b8a4

void FUN_14003b8a4(ulonglong param_1)

{
  byte bVar1;
  
  if (DAT_140073ae0 == DAT_140071348) {
    bVar1 = 0x40 - ((byte)DAT_140071348 & 0x3f) & 0x3f;
    DAT_140073ae0 = (param_1 >> bVar1 | param_1 << 0x40 - bVar1) ^ DAT_140071348;
    return;
  }
                    /* WARNING: Subroutine does not return */
  FUN_14003f348();
}

