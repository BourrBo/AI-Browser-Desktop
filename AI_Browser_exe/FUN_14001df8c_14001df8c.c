// FUN_14001df8c @ 14001df8c

ulonglong FUN_14001df8c(undefined8 param_1,undefined *param_2)

{
  undefined8 *puVar1;
  char cVar2;
  longlong *plVar3;
  ulonglong uVar4;
  undefined **local_res20;
  undefined **local_38;
  undefined **local_30;
  undefined ***local_28;
  
  plVar3 = (longlong *)0x0;
  cVar2 = FUN_1400239a8();
  if (cVar2 != '\0') {
    plVar3 = (longlong *)FUN_140026798(0x10);
    if (plVar3 == (longlong *)0x0) {
      plVar3 = (longlong *)0x0;
    }
    else {
      plVar3 = FUN_14001dadc(plVar3);
    }
  }
  local_res20 = _anon_3216043F::LastErrorGuiLogAppender::vftable;
  local_30 = FUN_1400239a0();
  local_38 = TeeLogAppender::vftable;
  local_28 = &local_res20;
  uVar4 = FUN_140023ba8(&DAT_140059248,param_2,(undefined **)&local_38);
  local_38 = LogAppender::vftable;
  local_res20 = LogAppender::vftable;
  if (plVar3 != (longlong *)0x0) {
    puVar1 = (undefined8 *)plVar3[1];
    if (puVar1 != (undefined8 *)0x0) {
      (**(code **)*puVar1)(puVar1,1);
    }
    puVar1 = (undefined8 *)*plVar3;
    if (puVar1 != (undefined8 *)0x0) {
      (**(code **)*puVar1)(puVar1,1);
    }
    thunk_FUN_14002d0c8(plVar3);
  }
  return uVar4 & 0xffffffff;
}

