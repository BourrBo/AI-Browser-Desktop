// FUN_1400269d4 @ 1400269d4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_1400269d4(void)

{
  code *pcVar1;
  BOOL BVar2;
  undefined1 *puVar3;
  undefined1 auStack_38 [8];
  undefined1 auStack_30 [48];
  
  puVar3 = auStack_38;
  BVar2 = IsProcessorFeaturePresent(0x17);
  if (BVar2 != 0) {
    pcVar1 = (code *)swi(0x29);
    (*pcVar1)(2);
    puVar3 = auStack_30;
  }
  *(undefined8 *)(puVar3 + -8) = 0x1400269ff;
  capture_previous_context((PCONTEXT)&DAT_140073410);
  _DAT_140073380 = *(undefined8 *)(puVar3 + 0x38);
  _DAT_1400734a8 = puVar3 + 0x40;
  _DAT_140073490 = *(undefined8 *)(puVar3 + 0x40);
  _DAT_140073370 = 0xc0000409;
  _DAT_140073374 = 1;
  _DAT_140073388 = 1;
  DAT_140073390 = 2;
  *(undefined8 *)(puVar3 + 0x20) = DAT_140071348;
  *(undefined8 *)(puVar3 + 0x28) = DAT_140071340;
  *(undefined8 *)(puVar3 + -8) = 0x140026aa1;
  DAT_140073508 = _DAT_140073380;
  __raise_securityfailure((_EXCEPTION_POINTERS *)&PTR_DAT_140059570);
  return;
}

