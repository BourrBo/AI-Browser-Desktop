// _Locinfo @ 1400032d0

/* Library Function - Single Match
    public: __cdecl std::_Locinfo::_Locinfo(char const * __ptr64) __ptr64
   
   Library: Visual Studio 2019 Release */

_Locinfo * __thiscall std::_Locinfo::_Locinfo(_Locinfo *this,char *param_1)

{
  code *pcVar1;
  _Locinfo *p_Var2;
  
  _Lockit::_Lockit((_Lockit *)this,0);
  *(undefined8 *)(this + 8) = 0;
  this[0x10] = (_Locinfo)0x0;
  *(undefined8 *)(this + 0x18) = 0;
  this[0x20] = (_Locinfo)0x0;
  *(undefined8 *)(this + 0x28) = 0;
  *(undefined2 *)(this + 0x30) = 0;
  *(undefined8 *)(this + 0x38) = 0;
  *(undefined2 *)(this + 0x40) = 0;
  *(undefined8 *)(this + 0x48) = 0;
  this[0x50] = (_Locinfo)0x0;
  *(undefined8 *)(this + 0x58) = 0;
  this[0x60] = (_Locinfo)0x0;
  if (param_1 != (char *)0x0) {
    _Locinfo_ctor(this,param_1);
    return this;
  }
  FUN_140024e88(0x140055688);
  pcVar1 = (code *)swi(3);
  p_Var2 = (_Locinfo *)(*pcVar1)();
  return p_Var2;
}

