// FUN_14000dcc8 @ 14000dcc8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14000dcc8(longlong param_1,undefined8 param_2,char param_3)

{
  longlong lVar1;
  _Cvtvec *p_Var2;
  undefined8 *puVar3;
  wchar_t *pwVar4;
  char *pcVar5;
  undefined1 auStackY_f8 [32];
  char local_c8 [8];
  wchar_t local_c0 [4];
  longlong local_b8;
  _Cvtvec local_b0 [2];
  _Cvtvec local_50;
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStackY_f8;
  lVar1 = FUN_14003a900();
  p_Var2 = _Getcvt(local_b0);
  local_50._Page = p_Var2->_Page;
  local_50._Mbcurmax = p_Var2->_Mbcurmax;
  local_50._Isclocale = p_Var2->_Isclocale;
  local_50._Isleadbyte[0] = p_Var2->_Isleadbyte[0];
  local_50._Isleadbyte[1] = p_Var2->_Isleadbyte[1];
  local_50._Isleadbyte[2] = p_Var2->_Isleadbyte[2];
  local_50._Isleadbyte[3] = p_Var2->_Isleadbyte[3];
  local_50._Isleadbyte._4_8_ = *(undefined8 *)(p_Var2->_Isleadbyte + 4);
  local_50._Isleadbyte._12_8_ = *(undefined8 *)(p_Var2->_Isleadbyte + 0xc);
  local_50._Isleadbyte._20_8_ = *(undefined8 *)(p_Var2->_Isleadbyte + 0x14);
  local_50._Isleadbyte._28_4_ = *(undefined4 *)(p_Var2->_Isleadbyte + 0x1c);
  *(undefined8 *)(param_1 + 0x10) = 0;
  *(undefined8 *)(param_1 + 0x20) = 0;
  *(undefined8 *)(param_1 + 0x28) = 0;
  pcVar5 = "";
  if (param_3 == '\0') {
    pcVar5 = *(char **)(lVar1 + 0x10);
  }
  local_b8 = param_1;
  _Getcvt(local_b0);
  puVar3 = FUN_140008504(pcVar5);
  *(undefined8 **)(param_1 + 0x10) = puVar3;
  pwVar4 = FUN_140008560("false",0,&local_50);
  *(wchar_t **)(param_1 + 0x20) = pwVar4;
  pwVar4 = FUN_140008560("true",0,&local_50);
  *(wchar_t **)(param_1 + 0x28) = pwVar4;
  if (param_3 == '\0') {
    *(undefined2 *)(param_1 + 0x18) = **(undefined2 **)(lVar1 + 0x58);
    *(undefined2 *)(param_1 + 0x1a) = **(undefined2 **)(lVar1 + 0x60);
  }
  else {
    local_c8[0] = '.';
    local_c0[0] = L'\0';
    local_b8 = 0;
    _Mbrtowc(local_c0,local_c8,1,(mbstate_t *)&local_b8,&local_50);
    *(wchar_t *)(param_1 + 0x18) = local_c0[0];
    local_c8[0] = ',';
    local_c0[0] = L'\0';
    local_b8 = 0;
    _Mbrtowc(local_c0,local_c8,1,(mbstate_t *)&local_b8,&local_50);
    *(wchar_t *)(param_1 + 0x1a) = local_c0[0];
  }
  return;
}

