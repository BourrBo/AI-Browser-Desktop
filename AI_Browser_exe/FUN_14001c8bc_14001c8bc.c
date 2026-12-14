// FUN_14001c8bc @ 14001c8bc

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined * FUN_14001c8bc(void)

{
  if (DAT_140072d58 == (undefined *)0x0) {
    _DAT_140072d40 = StreamLogAppender::vftable;
    _DAT_140072d48 = &DAT_140072fc0;
    DAT_140072d58 = &DAT_140072d40;
  }
  if (DAT_140072d60 == 1) {
    FUN_14001d9a0();
  }
  else if (DAT_140072d60 == 0) {
    DAT_140072d60 = 1;
    FUN_14001d8dc();
    DAT_140072d60 = 2;
  }
  return &DAT_140072d50;
}

