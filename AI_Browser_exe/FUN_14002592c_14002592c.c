// FUN_14002592c @ 14002592c

void FUN_14002592c(longlong param_1)

{
  longlong lVar1;
  ulonglong uVar2;
  _Lockit local_res8 [32];
  
  std::_Lockit::_Lockit(local_res8,2);
  *(undefined8 *)(param_1 + 8) = 1;
  uVar2 = 1;
  do {
    lVar1 = *(longlong *)(uVar2 * 8 + 0x140072f50);
    if ((lVar1 == 0) || (lVar1 == param_1)) break;
    uVar2 = uVar2 + 1;
    *(ulonglong *)(param_1 + 8) = uVar2;
  } while (uVar2 < 8);
  (&DAT_140072fa0)[uVar2] = (&DAT_140072fa0)[uVar2] + '\x01';
  *(longlong *)(uVar2 * 8 + 0x140072f50) = param_1;
  std::_Lockit::~_Lockit(local_res8);
  return;
}

