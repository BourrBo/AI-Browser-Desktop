// FUN_14004205c @ 14004205c

undefined8 FUN_14004205c(void)

{
  undefined8 uVar1;
  longlong lVar2;
  undefined8 *puVar3;
  
  uVar1 = DAT_140071348;
  puVar3 = &DAT_140074070;
  for (lVar2 = 0x1f; lVar2 != 0; lVar2 = lVar2 + -1) {
    *puVar3 = uVar1;
    puVar3 = puVar3 + 1;
  }
  return CONCAT71((int7)((ulonglong)uVar1 >> 8),1);
}

