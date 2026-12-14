// FUN_140026e94 @ 140026e94

void FUN_140026e94(void)

{
  code *pcVar1;
  bool bVar2;
  char cVar3;
  undefined8 uVar4;
  undefined4 *puVar5;
  ulonglong uVar6;
  undefined7 extraout_var;
  
  FUN_14003d758(2);
  uVar4 = FUN_1400275bc();
  _set_fmode((int)uVar4);
  uVar4 = FUN_140007788();
  puVar5 = FUN_14003f340();
  *puVar5 = (int)uVar4;
  uVar4 = __scrt_initialize_onexit_tables(1);
  if ((char)uVar4 != '\0') {
    FUN_140027614();
    atexit(FUN_140027650);
    uVar4 = FUN_14000ecfc();
    uVar6 = _configure_wide_argv((int)uVar4);
    if ((int)uVar6 == 0) {
      FUN_1400275c4();
      bVar2 = FUN_1400275f8();
      if ((int)CONCAT71(extraout_var,bVar2) != 0) {
        FUN_14003d7c4(0x140007788);
      }
      _guard_check_icall();
      _guard_check_icall();
      uVar4 = FUN_140007788();
      _configthreadlocale((int)uVar4);
      cVar3 = FUN_14000ecf0();
      if (cVar3 != '\0') {
        thunk_FUN_14003cd4c();
      }
      FUN_140007788();
      uVar4 = thunk_FUN_140007788();
      if ((int)uVar4 == 0) {
        return;
      }
    }
  }
  FUN_1400272c0(7);
  pcVar1 = (code *)swi(3);
  (*pcVar1)();
  return;
}

