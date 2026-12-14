// FUN_14001da08 @ 14001da08

undefined8 * FUN_14001da08(undefined8 *param_1,FILE *param_2)

{
  longlong *plVar1;
  FILE *pFVar2;
  char *pcVar3;
  char *pcVar4;
  undefined8 *local_res8;
  FILE *local_res10;
  longlong local_28 [2];
  
  plVar1 = param_1 + 1;
  *param_1 = _anon_3216043F::Console::Channel::vftable;
  pcVar4 = "CONOUT$";
  *plVar1 = 0;
  pcVar3 = "w";
  param_1[2] = param_2;
  local_res8 = param_1;
  pFVar2 = (FILE *)FUN_14003392c(0);
  if (param_2 == pFVar2) {
    pcVar4 = "CONIN$";
    pcVar3 = "r";
  }
  local_res10 = (FILE *)0x0;
  FUN_14003af4c(&local_res10,pcVar4,pcVar3,param_2);
  pFVar2 = local_res10;
  if (plVar1 != local_28) {
    pFVar2 = (FILE *)*plVar1;
    *plVar1 = (longlong)local_res10;
  }
  if (pFVar2 != (FILE *)0x0) {
    FUN_140033bb8(pFVar2);
  }
  std::_Lockit::_Lockit((_Lockit *)&local_res8,2);
  DAT_1400712d4 = 1;
  std::_Lockit::~_Lockit((_Lockit *)&local_res8);
  return param_1;
}

