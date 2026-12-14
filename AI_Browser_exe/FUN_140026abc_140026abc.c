// FUN_140026abc @ 140026abc

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140026abc(undefined4 param_1)

{
  code *pcVar1;
  BOOL BVar2;
  undefined1 *puVar3;
  undefined1 auStack_28 [8];
  undefined1 auStack_20 [32];
  
  puVar3 = auStack_28;
  BVar2 = IsProcessorFeaturePresent(0x17);
  if (BVar2 != 0) {
    pcVar1 = (code *)swi(0x29);
    (*pcVar1)(param_1);
    puVar3 = auStack_20;
  }
  *(undefined8 *)(puVar3 + -8) = 0x140026ae7;
  capture_current_context((PCONTEXT)&DAT_140073410);
  _DAT_140073380 = *(undefined8 *)(puVar3 + 0x28);
  _DAT_1400734a8 = puVar3 + 0x30;
  _DAT_140073370 = 0xc0000409;
  _DAT_140073374 = 1;
  _DAT_140073388 = 1;
  DAT_140073390 = (ulonglong)*(uint *)(puVar3 + 0x30);
  *(undefined8 *)(puVar3 + -8) = 0x140026b53;
  DAT_140073508 = _DAT_140073380;
  __raise_securityfailure((_EXCEPTION_POINTERS *)&PTR_DAT_140059570);
  return;
}

