// FUN_14003d760 @ 14003d760

undefined8 FUN_14003d760(void)

{
  byte bVar1;
  
  bVar1 = (byte)DAT_140071348 & 0x3f;
  return CONCAT71((int7)(DAT_140071348 >> 8),
                  (DAT_140073f98 ^ DAT_140071348) >> bVar1 != 0 ||
                  (DAT_140073f98 ^ DAT_140071348) << 0x40 - bVar1 != 0);
}

